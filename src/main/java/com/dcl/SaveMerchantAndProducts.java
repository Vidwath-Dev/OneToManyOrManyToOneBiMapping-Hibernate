package com.dcl;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveMerchantAndProducts {
	
	public static void main(String[] args) {
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		
		Merchant m=new Merchant();
		m.setName("yashu");
		m.setPhone(9380194488l);
		m.setGst_no("abcd1234");
		m.setEmail("yashu@gmail.com");
		m.setPassword("yashu@123");
		
		
		Product p1=new Product();
		p1.setName("TV");
		p1.setBrand("Sony");
		p1.setCategory("Electronics");
		p1.setCost(3000);
		p1.setMerchant(m);
		
		
		Product p2=new Product();
		p2.setName("fan");
		p2.setBrand("Usha");
		p2.setCategory("Electrical");
		p2.setCost(4000);
		p2.setMerchant(m);
		
		Product p3=new Product();
		p3.setName("mobile");
		p3.setBrand("vivo");
		p3.setCategory("Electrical");
		p3.setCost(5000);
		p3.setMerchant(m);
		
		m.setProduct(Arrays.asList(p1,p2,p3));
		
		
		man.persist(m);
		
		
		tran.commit();
	}

}