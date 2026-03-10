package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

System.out.println("Enter Vehicle Name:");
String name = sc.nextLine();

System.out.println("Enter Description:");
String desc = sc.nextLine();

System.out.println("Enter Status:");
String status = sc.nextLine();

Vehicle v = new Vehicle(name, desc, new Date(), status);

session.save(v);

tx.commit();

System.out.println("Vehicle Inserted Successfully");

// UPDATE USING ID

session = sf.openSession();
tx = session.beginTransaction();

System.out.println("Enter ID to Update:");
int id = sc.nextInt();
sc.nextLine();

Vehicle vehicle = session.get(Vehicle.class,id);

System.out.println("Enter New Name:");
String newname = sc.nextLine();

System.out.println("Enter New Status:");
String newstatus = sc.nextLine();

vehicle.setName(newname);
vehicle.setStatus(newstatus);

session.update(vehicle);

tx.commit();

System.out.println("Vehicle Updated Successfully");

session.close();
sf.close();
}
}
