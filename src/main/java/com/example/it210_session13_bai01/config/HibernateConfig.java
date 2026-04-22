package com.example.it210_session13_bai01.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        // 1. Cấu hình nguồn dữ liệu (DataSource)
        sessionFactory.setDataSource(dataSource());

        // 2. Chỉ định package chứa các Entity của nhà thuốc
        sessionFactory.setPackagesToScan("com.pharmacy.entity");

        // 3. Bổ sung các thuộc tính cấu hình quan trọng
        Properties props = new Properties();

        // Cấu hình Dialect cho MySQL 8+
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // Cấu hình tự động tạo/cập nhật bảng
        props.put("hibernate.hbm2ddl.auto", "update");

        // Hiển thị SQL ra Console để dễ debug trong quá trình học
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sessionFactory.setHibernateProperties(props);
        return sessionFactory;
    }

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/pharmacy_db");
        dataSource.setUsername("root");
        dataSource.setPassword("Cuong250806@");
        return dataSource;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        HibernateTransactionManager txManager = new HibernateTransactionManager();
        txManager.setSessionFactory(sessionFactory);
        return txManager;
    }
}
