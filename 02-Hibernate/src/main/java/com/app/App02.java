package com.app;

import com.app.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceUnit;
import jakarta.persistence.spi.PersistenceProvider;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;

public class App02 {

    public static void main(String[] args) {
        Map<String,Object> hbmProps = new HashMap<>();
//        hbmProps.put("jakarta.persistence.provider", "org.hibernate.jpa.HibernatePersistenceProvider");
        hbmProps.put("jakarta.persistence.jdbc.driver", "com.mysql.cj.jdbc.Driver");
        hbmProps.put("jakarta.persistence.jdbc.url", "jdbc:mysql://localhost:3306/hibernate_examples");
        hbmProps.put("jakarta.persistence.jdbc.user", "app_user");
        hbmProps.put("jakarta.persistence.jdbc.password", "app_user01");
        // Hibernate specific properties
//        hbmProps.put("hibernate.hbm2ddl.auto", "update"); // creates/updates tables automatically
        hbmProps.put("hibernate.hbm2ddl.auto", "create"); // drops and creates tables at start of application
//        hbmProps.put("hibernate.hbm2ddl.auto", "create-drop"); // create tables at start and drops at end of application
        hbmProps.put("hibernate.show_sql", "true"); // shows SQL in console
        hbmProps.put("hibernate.format_sql", "true"); // shows SQL in console
        // Define transaction type as RESOURCE_LOCAL for Java SE
        hbmProps.put("jakarta.persistence.transactionType", "RESOURCE_LOCAL");
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("java-hbm-pu",hbmProps) ;
        EntityManagerFactory emf = new HibernatePersistenceProvider().createEntityManagerFactory("java-hbm-pu",hbmProps) ;
        EntityManager em = emf.createEntityManager() ;

        em.getTransaction().begin();
        Product p1  = new Product();
        p1.setSku("SKU8y94t3");
        p1.setId(1);

        em.persist(p1);
        em.getTransaction().commit();

        em.close();
    }
}