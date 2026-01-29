package com.kodnest.jdbc.batchUpdates;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "INSERT INTO Department (didt, dname, dloc, noofEmployees) VALUES (?,?,?,?)";
        String url = "jdbc:mysql://localhost:3306/kodnest?user=root&password=Rishitha@123";
        String dpath = "com.mysql.cj.jdbc.Driver";
        Scanner sc = new Scanner(System.in);
        try {
        	Class.forName(dpath);
        	con = DriverManager.getConnection(url);
        	ps = con.prepareStatement(sql);
        	
        	rishi : while(true) {
        		System.out.println("Enter 1 to insert record or 2 to exit");
        		int choice = sc.nextInt();
        		switch (choice) 
        		{
        		case 1 ->{
        			System.out.println("Entr did, dname, dloc and noofEmployees");
        			int id = sc.nextInt();
        			String name = sc.next();
        			String loc = sc.next();
        			int noe = sc.nextInt();
        			
        			ps.setInt(1, id);
        			ps.setString(2, name);
        			ps.setString(3, loc);
        			ps.setInt(4, noe);
        			
        			ps.addBatch();
        		} 
        		case 2 ->{
        			break rishi;
        		}
        		}
        	}
        	int result[] = ps.executeBatch();
        	for (int i : result) {
        		System.out.print(i + " ");
        	}
        	System.out.println();
        } catch (Exception e) {
        	e.printStackTrace();
        } finally {
        	try {
        		if (con != null) con.close();
        		if (ps != null) ps.close();
        		if (sc != null) sc.close();
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        }
    }
}
