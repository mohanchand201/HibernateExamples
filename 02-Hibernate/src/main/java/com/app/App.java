package com.app;

import com.app.config.PersistenceConfig;
import com.app.entity.Product;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        PersistenceConfig persistenceConfig = new PersistenceConfig("java-hbm-pu","com.app.entity") ;
        HashMap<String,String> propsMap = new HashMap<>();
        propsMap.put("hibernate.dialect","org.hibernate.dialect.MySQLDialect") ;
        propsMap.put("hibernate.show_sql","true") ;
        propsMap.put("hibernate.format_sql","true") ;
        propsMap.put("hibernate.hbm2ddl.auto","create") ;
        EntityManagerFactory emf = new HibernatePersistenceProvider().createContainerEntityManagerFactory(persistenceConfig,propsMap ) ;
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Product p = new Product();
            p.setId(1);
            p.setSku("SKU#423");
            em.persist(p);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
