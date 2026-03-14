package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.klu.entity.Product;




public class MainApp {
	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session s=sf.openSession();
		Transaction tx=s.beginTransaction();
		Product p=new Product("mobile","samsung","active");
		s.persist(p);
		tx.commit();
		s.close();
		
		String hql="update Product set name=:name where id=:id";
		s=sf.openSession();
		Transaction tx1=s.beginTransaction();
		MutationQuery query = s.createMutationQuery(hql);
		query.setParameter("name","yesh");
		query.setParameter("id", 1);
		tx1.commit();
		int res=query.executeUpdate();
		System.out.println(res);
		s.close();
		
		String hql1="Delete from Product where id=:id";
		s=sf.openSession();
		Transaction tx2=s.beginTransaction();
		MutationQuery query1 = s.createMutationQuery(hql1);
		query1.setParameter("id",1);
		int res1=query1.executeUpdate();
		System.out.println(res1);
		tx2.commit();
		s.close();
		
		String pg="from Product";
		s=sf.openSession();
		Query<Product> p1 = s.createQuery(pg, Product.class);
		p1.setFirstResult(0);
		p1.setMaxResults(3);
		List<Product> l=p1.getResultList();
		l.forEach(pod->System.out.println(pod));
		
		
				
	}

}
