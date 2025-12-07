package com.vistoraai.dbcrawler.crawler;

import java.io.File;
import java.io.FileWriter;
import java.util.List;
import java.util.Map;

public class ModelGenerator {

    private static final String BASE_PACKAGE = "com.vistoraai.dbcrawler.generated";

    public void generateModels(Map<String, Object> metadata) {

        Map<String, List<Map<String, String>>> columns =
                (Map<String, List<Map<String, String>>>) metadata.get("columns");

        Map<String, List<Map<String, String>>> foreignKeys =
                (Map<String, List<Map<String, String>>>) metadata.get("foreignKeys");

        for (String table : columns.keySet()) {
            generateModelForTable(table, columns.get(table), foreignKeys.get(table));
        }
    }

    private void generateModelForTable(String table,
                                       List<Map<String, String>> cols,
                                       List<Map<String, String>> fks) {

        try {
            String className = toClassName(table);

            // Create file
            String path = System.getProperty("user.dir") +
                    "/src/main/java/" +
                    BASE_PACKAGE.replace(".", "/") +
                    "/" + className + ".java";

            System.out.println("WRITING FILE TO: " + path);

            File file = new File(path);
            file.getParentFile().mkdirs();
            file.createNewFile();

            FileWriter writer = new FileWriter(file);

            // Write package
            writer.write("package " + BASE_PACKAGE + ";\n\n");

            writer.write("public class " + className + " {\n\n");

            // Write fields
            for (Map<String, String> col : cols) {
                writer.write("    private " + mapType(col.get("type")) +
                        " " + col.get("name") + ";\n");
            }

            // Write foreign key relationships
            if (fks != null) {
                for (Map<String, String> fk : fks) {
                    String refTable = fk.get("pk_table");
                    writer.write("    private " + toClassName(refTable) +
                            " " + fk.get("fk_column") + "_ref;\n");
                }
            }

            writer.write("\n}\n");
            writer.close();

        } catch (Exception e) {
            throw new RuntimeException("Error generating model for table " + table, e);
        }
    }

    // Convert SQL table to Java ClassName
    private String toClassName(String table) {
        return Character.toUpperCase(table.charAt(0)) + table.substring(1);
    }

    // SQL → Java type mapping
    private String mapType(String sqlType) {

        sqlType = sqlType.toUpperCase();

        switch (sqlType) {
            case "INT":
            case "INTEGER":
                return "int";

            case "BIGINT":
                return "long";

            case "VARCHAR":
            case "TEXT":
            case "CHAR":
                return "String";

            case "DATE":
                return "java.sql.Date";

            case "DATETIME":
            case "TIMESTAMP":
                return "java.sql.Timestamp";

            case "DECIMAL":
            case "FLOAT":
            case "DOUBLE":
                return "double";

            default:
                return "String"; // fallback
        }
    }
}

