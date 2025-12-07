package com.vistoraai.dbcrawler.crawler;

import com.vistoraai.dbcrawler.config.DbConfig;
import com.vistoraai.dbcrawler.config.DatabaseConnector;

import java.sql.*;
import java.util.*;

public class DbCrawlerService {

    public Map<String, Object> crawlDatabase() {
        Map<String, Object> result = new HashMap<>();

        try (Connection connection = DatabaseConnector.getConnection()) {

            DatabaseMetaData metaData = connection.getMetaData();
            DbConfig config = DbConfig.load();
            String schema = config.getDatabase();

            // 1. Get Tables
            List<String> tables = new ArrayList<>();
            ResultSet tableResult = metaData.getTables(schema, null, "%", new String[]{"TABLE"});

            while (tableResult.next()) {
                String tableName = tableResult.getString("TABLE_NAME");
                tables.add(tableName);
            }

            result.put("tables", tables);

            // 2. Columns
            Map<String, List<Map<String, String>>> tableColumns = new HashMap<>();

            for (String table : tables) {
                ResultSet columns = metaData.getColumns(schema, null, table, "%");
                List<Map<String, String>> colList = new ArrayList<>();

                while (columns.next()) {
                    Map<String, String> col = new HashMap<>();
                    col.put("name", columns.getString("COLUMN_NAME"));
                    col.put("type", columns.getString("TYPE_NAME"));
                    col.put("size", columns.getString("COLUMN_SIZE"));
                    col.put("nullable", columns.getString("IS_NULLABLE"));
                    colList.add(col);
                }

                tableColumns.put(table, colList);
            }

            result.put("columns", tableColumns);

            // 3. Primary Keys
            Map<String, List<String>> primaryKeys = new HashMap<>();

            for (String table : tables) {
                ResultSet pk = metaData.getPrimaryKeys(schema, null, table);
                List<String> pks = new ArrayList<>();

                while (pk.next()) {
                    pks.add(pk.getString("COLUMN_NAME"));
                }

                primaryKeys.put(table, pks);
            }

            result.put("primaryKeys", primaryKeys);

            // 4. Foreign Keys
            Map<String, List<Map<String, String>>> foreignKeys = new HashMap<>();

            for (String table : tables) {
                ResultSet fk = metaData.getImportedKeys(schema, null, table);
                List<Map<String, String>> fkList = new ArrayList<>();

                while (fk.next()) {
                    Map<String, String> f = new HashMap<>();
                    f.put("fk_column", fk.getString("FKCOLUMN_NAME"));
                    f.put("pk_table", fk.getString("PKTABLE_NAME"));
                    f.put("pk_column", fk.getString("PKCOLUMN_NAME"));
                    fkList.add(f);
                }

                foreignKeys.put(table, fkList);
            }

            result.put("foreignKeys", foreignKeys);

        } catch (Exception e) {
            throw new RuntimeException("Error crawling database", e);
        }

        return result;
    }
}
