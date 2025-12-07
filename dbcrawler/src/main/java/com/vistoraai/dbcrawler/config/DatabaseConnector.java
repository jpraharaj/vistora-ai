package com.vistoraai.dbcrawler.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnector {

    public static Connection getConnection() {
        try {
            DbConfig config = DbConfig.load();

            String url = "jdbc:mysql://"
                    + config.getHost() + ":"
                    + config.getPort() + "/"
                    + config.getDatabase()
                    + "?useSSL=false&serverTimezone=UTC&nullCatalogMeansCurrent=true";


            return DriverManager.getConnection(
                    url,
                    config.getUsername(),
                    config.getPassword()
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to connect to MySQL", e);
        }
    }
}
