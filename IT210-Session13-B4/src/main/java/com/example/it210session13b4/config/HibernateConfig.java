package com.example.it210session13b4.config;


import java.util.Properties;
import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.*;
import org.springframework.orm.hibernate5.*;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
@EnableTransactionManagement
@ComponentScan("com.example")
public class HibernateConfig {

    // ================= DATA SOURCE =================
    @Bean
    public DataSource dataSource() {
        HikariDataSource ds = new HikariDataSource();

        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/pharmacy_db?createDatabaseIfNotExist=true");
        ds.setUsername("root");
        ds.setPassword("123456");

        return ds;
    }

    // ================= SESSION FACTORY =================
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource ds) {

        LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
        sf.setDataSource(ds);

        // package chứa entity Medicine
        sf.setPackagesToScan("com.example.entity");

        Properties props = new Properties();

        // bắt buộc để Hibernate hiểu DB
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // tự động tạo/update bảng từ Entity
        props.put("hibernate.hbm2ddl.auto", "update");

        // debug SQL
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sf.setHibernateProperties(props);

        return sf;
    }

    // ================= TRANSACTION MANAGER =================
    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sf) {
        return new HibernateTransactionManager(sf);
    }
}