package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

//        Employee e1 = new Employee();
//        e1.setEmp_id(1);
//        e1.setEmp_name("niki");
//        e1.setPh_no(9008276694L);
//        
//        Employee e2 = new Employee();
//        e2.setEmp_id(2);
//        e2.setEmp_name("abc");
//        e2.setPh_no(9008276687L);
//        
//        Employee e3 = new Employee();
//        e3.setEmp_id(3);
//        e3.setEmp_name("xyz");
//        e3.setPh_no(9008376694L);
//
//        et.begin();
//        em.persist(e1);
//        em.persist(e2);
//        em.persist(e3);
//        
//        et.commit();
//        System.out.println("values inserted");

//        Employee e4 = em.find(Employee.class, 1);
//        et.begin();
//        e4.setEmp_name("saki");
//        et.commit();
//        System.out.println("values updated");
        
        Employee e5=em.find(Employee.class,2);
//        System.out.println(e5.getEmp_id()+" "+e5.getEmp_name()+" "+e5.getPh_no());
//        et.begin();
//        em.persist(e5);
//        et.commit();
//        System.out.println();
        
        
        Employee e6=em.find(Employee.class,3);
        et.begin();
        em.remove(e6);
        et.commit();
        System.out.println("value deleted");
        em.close();
        emf.close();
    }
}