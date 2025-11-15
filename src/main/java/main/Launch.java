package main;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import model.Employee;

public class Launch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration config=new Configuration();
		config.configure();
		SessionFactory sessionfactory=config.buildSessionFactory();
		Session session=sessionfactory.openSession();
		Transaction transaction=session.beginTransaction();
		Employee emp=new Employee();
		emp.setEid(1060);
		emp.setEName("Ram Babu");
		emp.setESalary(85000.5);
		session.persist(emp);
		transaction.commit();
		

	}

}
