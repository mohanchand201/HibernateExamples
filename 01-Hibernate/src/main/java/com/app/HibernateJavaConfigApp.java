package com.app;

import com.app.config.CustomPersistenceConfig;
import com.app.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;

/**
 * Hibernate connection using CustomPersistenceConfig class
 */
public class HibernateJavaConfigApp
{
    public static void main(String[] args) {
        HashMap<String,String> customProps = new HashMap<>();
        customProps.put("hibernate.dialect","org.hibernate.dialect.MySQLDialect");
        customProps.put("hibernate.show_sql","true");
        customProps.put("hibernate.format_sql","true");
        customProps.put("hibernate.hbm2ddl.auto","create"); // cleans up the schema
        // generates both drop and create ddl's
//        customProps.put("jakarta.persistence.schema-generation.database.action","drop-and-create");
        CustomPersistenceConfig peristenceConfig = new CustomPersistenceConfig("java-hibernate-pu" , "com.app.entity") ;
        EntityManagerFactory emf = new HibernatePersistenceProvider().createContainerEntityManagerFactory(peristenceConfig ,customProps);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Employee e2 = new Employee(2,"Ravi");
//            em.persist(e2);
            em.persist(new Employee(1,"Mohan"));
            em.persist(new Employee(2,"Ravi"));

            em.getTransaction().commit();
        }finally {
            em.close();
        }
    }

}
