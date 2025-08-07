package com.fullstack.jpa;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

public class Service {

	private static SessionFactory factory = new Configuration().configure().buildSessionFactory();

	public static void main(String[] args) {

		// saveData();

		hcql();

	}

	static void saveData() {

		Session session = factory.openSession();

		Transaction transaction = session.beginTransaction();

		Employee employee = new Employee("APARNA", 555000.96);

		session.save(employee);

		transaction.commit();
	}

	static void hcql() {
		// filter employee those who have salary>=50000.00

		Session session = factory.openSession();

		Criteria criteria = session.createCriteria(Employee.class);

		Criterion criterion = Restrictions.eq("empName", "LAKSHMI");

		List<Employee> employees = criteria.add(criterion).list();

		employees.forEach(System.out::println);
	}

}
