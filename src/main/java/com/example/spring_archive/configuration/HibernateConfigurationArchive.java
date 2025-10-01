//package com.example.spring_archive.configuration;
//
//import org.hibernate.SessionFactory;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.datasource.DriverManagerDataSource;
//import org.springframework.orm.hibernate5.HibernateTransactionManager;
//import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import javax.sql.DataSource;
//import java.util.Properties;
//
//@Configuration
//@EnableTransactionManagement
//public class HibernateConfigurationArchive {
//
//    @Value("${spring.datasource.archive.driver-class-name}")
//    private String jdbcDriverClassName;
//
//    @Value("${spring.datasource.archive.url}")
//    private String jdbcUrl;
//
//    @Value("${spring.datasource.archive.username}")
//    private String jdbcUsername;
//
//    @Value("${spring.datasource.archive.password}")
//    private String jdbcPassword;
//
//    @Value("${hibernate.dialect}")
//    private String hibernateDialect;
//
//    @Value("${hibernate.show_sql}")
//    private String hibernateShowSql;
//
//    @Value("${hibernate.format_sql}")
//    private String hibernateFormatSql;
//
//    @Value("${hibernate.jdbc.batch_size}")
//    private String hibernateJdbcBatchSize;
//
//    @Bean(name = "archiveDataSource")
//    @Qualifier("archiveDataSource")
//    public DataSource archiveDataSource() {
//        DriverManagerDataSource ds = new DriverManagerDataSource();
//        ds.setDriverClassName(jdbcDriverClassName);
//        ds.setUrl(jdbcUrl);
//        ds.setUsername(jdbcUsername);
//        ds.setPassword(jdbcPassword);
//        return ds;
//    }
//
//    @Bean(name = "archiveSessionFactory")
//    public LocalSessionFactoryBean archiveSessionFactory() {
//        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
//        sessionFactory.setDataSource(archiveDataSource());
//        sessionFactory.setPackagesToScan("com.example.spring_archive.entity");
//        sessionFactory.setHibernateProperties(hibernateProperties());
//        return sessionFactory;
//    }
//
//    @Bean(name = "archiveTransactionManager")
//    public HibernateTransactionManager archiveTransactionManager() {
//        HibernateTransactionManager txManager = new HibernateTransactionManager();
//        txManager.setSessionFactory(archiveSessionFactory().getObject());
//        return txManager;
//    }
//
//    // --------- JdbcTemplate ---------
//    @Bean(name = "archiveJdbcTemplate")
//    public JdbcTemplate archiveJdbcTemplate(@Qualifier("archiveDataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//
//    private Properties hibernateProperties() {
//        Properties props = new Properties();
//        props.put("hibernate.dialect", hibernateDialect);
//        props.put("hibernate.show_sql", hibernateShowSql);
////        props.put("hibernate.format_sql", hibernateFormatSql);
////        props.put("hibernate.jdbc.batch_size", hibernateJdbcBatchSize);
////        props.put("hibernate.temp.use_jdbc_metadata_defaults", false);
////        props.put("hibernate.jdbc.lob.non_contextual_creation", true);
////        props.put("hibernate.jdbc.use_streams_for_binary", true);
////        props.put("hibernate.cache.use_second_level_cache", true);
////        props.put("hibernate.cache.use_query_cache", true);
////        props.put("hibernate.cache.region.factory_class", "org.hibernate.cache.ehcache.EhCacheRegionFactory");
//        return props;
//    }
//}
