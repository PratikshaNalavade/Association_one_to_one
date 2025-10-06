package com.mainclass;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Laptop;
import com.entities.Student;

public class InsertOnetoOne {

	public static void main(String[] args) {
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		cfg.addAnnotatedClass(Laptop.class);
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		Laptop l = new Laptop();
		l.setL_id(20000);
		l.setLname("Dell");
		
		ss.persist(l);
		
		Student s=new Student();
		s.setSname("Avikshar");
		s.setCity("Patoda");
		s.setEmail("A@gmail.com");
		s.setSur_name("Tambe");
		s.setLaptop(l);
		
				
		ss.persist(s);
		tr.commit();
		ss.close();
		
		System.out.println("Data is inserted");
		
	}

}
