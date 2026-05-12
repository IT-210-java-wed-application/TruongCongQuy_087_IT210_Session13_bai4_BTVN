package com.re.ss13.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = "com.re")
public class HibernateConfig {


    @Bean
    public DataSource dataSource() {

        DriverManagerDataSource ds = new DriverManagerDataSource();

        // Driver MySQL
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");

        // URL database
        ds.setUrl("jdbc:mysql://localhost:3306/pharmacy_db");

        // Username
        ds.setUsername("root");

        // Password
        ds.setPassword("Qazxsw2006@");

        return ds;
    }


    @Bean
    public LocalSessionFactoryBean sessionFactory() {

        LocalSessionFactoryBean factory =
                new LocalSessionFactoryBean();

        // Gắn datasource
        factory.setDataSource(dataSource());

        // Quét package chứa Entity
        factory.setPackagesToScan("com.re");

        // Hibernate properties
        Properties props = new Properties();

        // Dialect MySQL
        props.put(
                "hibernate.dialect",
                "org.hibernate.dialect.MySQL8Dialect"
        );

        // Tự động tạo/update bảng
        props.put(
                "hibernate.hbm2ddl.auto",
                "update"
        );

        // Hiện SQL ra console
        props.put(
                "hibernate.show_sql",
                "true"
        );

        factory.setHibernateProperties(props);

        return factory;
    }


    @Bean
    public HibernateTransactionManager transactionManager(
            SessionFactory sessionFactory) {

        HibernateTransactionManager tx =
                new HibernateTransactionManager();

        tx.setSessionFactory(sessionFactory);

        return tx;
    }
}

