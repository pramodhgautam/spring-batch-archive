package com.example.spring_archive.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Value("${spring.datasource.url}")
    private String mainUrl;

    @Value("${spring.datasource.username}")
    private String mainUsername;

    @Value("${spring.datasource.password}")
    private String mainPassword;

    @Value("${spring.datasource.driver-class-name}")
    private String mainDriverClassName;

    @Value("${archive.datasource.url}")
    private String archiveUrl;

    @Value("${archive.datasource.username}")
    private String archiveUsername;

    @Value("${archive.datasource.password}")
    private String archivePassword;

    @Value("${archive.datasource.driver-class-name}")
    private String archiveDriverClassName;

    // Primary DataSource (for Spring Batch metadata)
    @Primary
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(mainDriverClassName);
        dataSource.setUrl(mainUrl);
        dataSource.setUsername(mainUsername);
        dataSource.setPassword(mainPassword);
        return dataSource;
    }

    // Archive DataSource
    @Bean(name = "archiveDataSource")
    public DataSource archiveDataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(archiveDriverClassName);
        dataSource.setUrl(archiveUrl);
        dataSource.setUsername(archiveUsername);
        dataSource.setPassword(archivePassword);
        return dataSource;
    }

    // JdbcTemplates
    @Bean(name = "mainJdbcTemplate")
    public JdbcTemplate mainJdbcTemplate() {
        return new JdbcTemplate(dataSource());
    }

    @Bean(name = "archiveJdbcTemplate")
    public JdbcTemplate archiveJdbcTemplate() {
        return new JdbcTemplate(archiveDataSource());
    }
}