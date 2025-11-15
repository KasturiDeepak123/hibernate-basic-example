package main;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import model.Employee;

public class Launch1 {

	public static void main(String[] args) {
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;
		boolean flag=false;
		Configuration config=new Configuration();
		config.configure();
		sessionFactory=config.buildSessionFactory();
		session=sessionFactory.openSession();
		Employee emp=new Employee();
		emp.setEid(101);
		emp.setEName("Harika");
		emp.setESalary(250000.6);
		try {
			transaction=session.beginTransaction();
			session.persist(emp);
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
