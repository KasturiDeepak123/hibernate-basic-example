package main;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import model.Employee;

public class GetEmployeeData {

	public static void main(String[] args) {
		SessionFactory sessionFactory=new Configuration().configure().addAnnotatedClass(Employee.class).buildSessionFactory();
		Session session=sessionFactory.openSession();
		
		try {
			
			//Employee emp=session.get(Employee.class, 100);
			Employee emp=session.getReference(Employee.class, 100);
			System.out.println(emp);
		}
		catch(HibernateException e) {
			e.printStackTrace();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			
			session.close();
			sessionFactory.close();
		}

	}

}
