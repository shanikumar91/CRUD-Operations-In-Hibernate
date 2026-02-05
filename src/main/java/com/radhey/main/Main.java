package com.radhey.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.radhey.config.HibernateConfig;
import com.radhey.entity.Employee;

public class Main {
	public static void main(String[] args) {
		System.out.println("Hare Krishna");
		Employee emp = new Employee("Goverdhan","male",210000,"India");
		
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
//		Insert data into a database
		session.persist(emp);
		transaction.commit();
		
//		Read data from the database
//		Employee emp1 = session.get(Employee.class, 2);
//		System.out.println(emp1);
		
//		Update data into database
//		Employee emp1 = session.get(Employee.class, 1);
//		emp1.setName("krishna");
//		session.merge(emp1);
//		transaction.commit();
		
		
//		Remove data from the database
//		Employee emp1 = session.get(Employee.class, 2);
//		session.remove(emp1);
//		transaction.commit();
		
		 session.close();
		System.out.println("Hare Ram");
	}

}
