package com.app;

import com.app.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hibernate connection using persistence.xml file
 */
public class App
{
    public static void main( String[] args )
    {
        // if you use persistence.xml file use Persistence class
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("xml-hibernate-pu");
        EntityManager em = emf.createEntityManager() ; // represents the context ( persistence context )
        try {
            em.getTransaction().begin();

            Employee emp = new Employee(1, "Mohan") ;

            // Add an entity to peristence context -> at end of transaction context is mirrored to database i.e converted to sql
            em.persist(emp);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
