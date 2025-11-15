package main;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import model.Employee;

public class LaunchUpdate {

	public static void main(String[] args) {
		SessionFactory sessionFactory = new Configuration().addAnnotatedClass(Employee.class).configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction transaction=null;
		boolean flag=false;
		try {
			transaction=session.beginTransaction();
			Employee emp=new Employee();
			emp.setEid(102);
			emp.setEName("Ram Reddy");
			emp.setESalary(45000.6);
			session.merge(emp);
			flag=true;
			
		}
		catch(HibernateException e) {
			e.printStackTrace();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			if(flag) {
				transaction.commit();
			}
			else {
				transaction.rollback();
			}
			session.close();
			sessionFactory.close();
		}
	}

}
