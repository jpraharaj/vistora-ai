package com.vistoraai.dbcrawler.config;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class DbConfig {
    private String host;
    private int port;
    private String database;
    private String username;
    private String password;

    // Getters
    public String getHost() { return host; }
    public int getPort() { return port; }
    public String getDatabase() { return database; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // Load JSON file
    public static DbConfig load() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream input = DbConfig.class.getClassLoader().getResourceAsStream("dbconfig.json");
            return mapper.readValue(input, DbConfig.class);
        } catch (Exception e) {
            throw new RuntimeException("Error reading DB config JSON", e);
        }
    }
}


