package com.mapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainClass {

	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Product.class);
		cfg.addAnnotatedClass(ProductWarrenty.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr =  ss.beginTransaction();
		
		Product p  = new Product(
			    1001, "Laptop",
			    "Dell",
			    "Electronics",
			    "DELL-5420",
			    65000.00,
			    10,
			    "Silver",
			    "Dell Inspiron Laptop",
			    LocalDate.of(2026, 1, 10),
			    LocalDate.of(2029, 1, 10),
			    "ABC Suppliers",
			    "abc@gmail.com",
			    "Available",
			    LocalDateTime.now());
		ss.persist(p);
		
		ProductWarrenty pw = new ProductWarrenty(
				2001,"WAR-1001",
			    "Extended Warranty",
			    24,
			    LocalDate.of(2026, 1, 10),
			    LocalDate.of(2028, 1, 10),
			    "Covers hardware and manufacturing defects",
			    "Physical damage is not covered",
			    "Dell Service Center Pune",
			    "9876543210",
			    true,
			    true,
			    "Active",
			    LocalDateTime.now(),
			    p);
		ss.persist(pw);
		
		tr.commit();
		ss.close();
		
		
	}
	
}
