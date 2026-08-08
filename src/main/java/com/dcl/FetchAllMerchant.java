package com.dcl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class FetchAllMerchant {

	public static void main(String[] args) {
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		Query q=man.createQuery("Select m from Merchant m");
//		Query q=man.createNamedQuery("fetchAllMerchant");
		
		List<Merchant> li=q.getResultList();
		
		if(li.size()>0) {
			for(Merchant m:li) {
				System.out.println(m);
			}
		}
		else {
			System.err.println("Not Found");
		}
		
	}
}
