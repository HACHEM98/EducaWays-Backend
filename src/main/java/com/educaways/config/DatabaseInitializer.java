package com.educaways.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Slf4j
@Configuration
public class DatabaseInitializer {
    
    @Value("${spring.datasource.url}")
    private String datasourceUrl;
    
    @Value("${spring.datasource.username}")
    private String username;
    
    @Value("${spring.datasource.password:}")
    private String password;
    
    @Bean(name = "databaseCreator")
    public DatabaseCreator databaseCreator() {
        return new DatabaseCreator();
    }
    
    @Bean
    @Primary
    @DependsOn("databaseCreator")
    public DataSource dataSource(DataSourceProperties properties) {
        // Database should be created by databaseCreator bean
        return DataSourceBuilder.create()
                .url(datasourceUrl)
                .username(username)
                .password(password)
                .driverClassName(properties.getDriverClassName())
                .build();
    }
    
    private class DatabaseCreator {
        public DatabaseCreator() {
            try {
                String dbName = extractDatabaseName(datasourceUrl);
                if (dbName != null) {
                    String serverUrl = datasourceUrl.substring(0, datasourceUrl.lastIndexOf('/'));
                    log.info("Creating database '{}' if it doesn't exist...", dbName);
                    
                    try (var connection = DataSourceBuilder.create()
                            .url(serverUrl)
                            .username(username)
                            .password(password)
                            .driverClassName("com.mysql.cj.jdbc.Driver")
                            .build()
                            .getConnection();
                         var statement = connection.createStatement()) {
                        
                        String createDbSql = "CREATE DATABASE IF NOT EXISTS `" + dbName + "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
                        statement.executeUpdate(createDbSql);
                        log.info("Database '{}' is ready", dbName);
                    }
                }
            } catch (Exception e) {
                log.warn("Could not automatically create database: {}. Please create it manually: CREATE DATABASE educaways;", e.getMessage());
            }
        }
    }
    
    private String extractDatabaseName(String url) {
        try {
            int lastSlash = url.lastIndexOf('/');
            if (lastSlash == -1) return null;
            String dbPart = url.substring(lastSlash + 1);
            int qm = dbPart.indexOf('?');
            return qm != -1 ? dbPart.substring(0, qm).trim() : dbPart.trim();
        } catch (Exception e) {
            return null;
        }
    }
}
