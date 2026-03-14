package com.klu.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);
        Transaction tx = null;

        while(true)
        {
            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Insert Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product Price");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {

            // INSERT
            case 1:

                tx = session.beginTransaction();

                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Description: ");
                String desc = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                Product p = new Product(name, desc, price, qty);

                session.persist(p);

                tx.commit();

                System.out.println("Product inserted successfully");
                break;


            // VIEW
            case 2:

                List<Product> list = session.createQuery("from Product", Product.class).list();

                System.out.println("\nID | Name | Description | Price | Quantity");

                for(Product pr : list)
                {
                    System.out.println(
                            pr.getId()+" | "+
                            pr.getName()+" | "+
                            pr.getDescription()+" | "+
                            pr.getPrice()+" | "+
                            pr.getQuantity()
                            );
                }

                break;


            // UPDATE
            case 3:

                tx = session.beginTransaction();

                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();

                Product p1 = session.get(Product.class, id);

                if(p1!=null)
                {
                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    p1.setPrice(newPrice);

                    tx.commit();

                    System.out.println("Product updated successfully");
                }
                else
                {
                    System.out.println("Product not found");
                }

                break;


            // DELETE
            case 4:

                tx = session.beginTransaction();

                System.out.print("Enter Product ID to delete: ");
                int did = sc.nextInt();

                Product p2 = session.get(Product.class, did);

                if(p2!=null)
                {
                    session.remove(p2);
                    tx.commit();

                    System.out.println("Product deleted successfully");
                }
                else
                {
                    System.out.println("Product not found");
                }

                break;


            // EXIT
            case 5:

                session.close();
                sf.close();
                sc.close();

                System.out.println("Application Closed");
                System.exit(0);

            default:
                System.out.println("Invalid choice");

            }
        }

    }
}