package com;

import java.security.KeyStore.Entry;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {

	public static void main(String[] args) {
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em= emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		
		Aadharcard a= new Aadharcard();
		a.setAno(123456);
		a.setDob("26/02/2004");
		a.setFname("mohan");
		a.setPincode(637209);
		a.setAddress("chennai");
		
		
		Person p= new Person();
		p.setId(1);
		p.setAge(20);
		p.setName("logesh");
		p.setPhone(47965412);
		p.setGender("male");
		p.setAadharcard(a);
		
		
		et.begin();
		em.persist(p);
		em.persist(a);
		et.commit();
		System.out.println("data saved successfully");
		
	}
}
