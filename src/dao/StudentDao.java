package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class StudentDao {
	
	Connection con;
	Scanner sc;
	PreparedStatement pre;
	
	public StudentDao(Connection con, Scanner sc) {
		this.con = con;
		this.sc = sc;
	}
	
	
	public void menu() {
		
		int choice;
		
		do {
			
			System.out.println("1. Add Student");
			System.out.println("2. View Students");
			System.out.println("3. Search Student by ID");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Count Students");
			System.out.println("7. Find Topper");
			System.out.println("8. Find Average Marks");
			System.out.println("0. Exist");
			
			System.out.println("enter your choice");
			choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				addStudent();
				break;
				
			case 2:
				allStudent();
				break;
				
			case 3:
				findStudent();
				break;
				
			case 4:
				updateStudent();
				break;
				
			case 5:
				deleteStudent();
				break;
				
			case 6:
				countStudent();
				break;
				
			case 7:
				topperStudent();
				break;
				
			case 8:
				avgStudent();
				break;
				
				default :
		
					System.out.println("enter correct");
				break;
			
			}
			
		}while(choice != 0);
		
	}
	
	
	
	public void addStudent() {

		
		try {
		
			
			String query = "INSERT INTO STUDENT (NAME, AGE, COURSE, MARKS) VALUES (? ,?, ?, ?)";
			
			pre = con.prepareStatement(query);
			
			
			while(true) {
				
				System.out.println("enter name");
				String name = sc.next();
				
				System.out.println("enter age");
				int age = sc.nextInt();
				
				System.out.println("enter course");
				String course = sc.next();
				
				System.out.println("enter mark");
				int mark = sc.nextInt();
			
		
				
		
			pre.setString(1, name);
			pre.setInt(2, age);
			pre.setString(3, course);
			pre.setInt(4, mark);
			
			int affect = pre.executeUpdate();
			
			if(affect > 0) {
				
				System.out.println("data added");
				
			}
			
			
			System.out.println("need to add more data Y/N ?");
		String choice = sc.next();
			
			if(choice.equalsIgnoreCase("N")) {
				
			return;
				
			}
		
			}
			

			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	public void allStudent() {
		
		
		try {
		
		String query = "SELECT * FROM STUDENT";
		
		pre = con.prepareStatement(query);
		
		ResultSet res = pre.executeQuery();
		
		while(res.next()) {
			
			int id = res.getInt("id");
			String name = res.getString("name");
			int age = res.getInt("age");
			String course = res.getString("course");
			int mark = res.getInt("marks");
			
			
			System.out.print("Id: "+id+" ");
			System.out.print("name: "+name+" ");
			System.out.print("age: "+age+" ");
			System.out.print("course: "+course+" ");
			System.out.print("makrs: "+mark+" ");
			System.out.println();
		}
		
		
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
		
		
		
	}
	
	
	
	public void findStudent() {
		
		System.out.println("enter id");
		int id = sc.nextInt();
		
		try {
			
		String query = "SELECT * FROM STUDENT WHERE ID = ?";
		
		pre = con.prepareStatement(query);
		
		pre.setInt(1, id);
		
		ResultSet res = pre.executeQuery();
		
		if(res.next()) {
			
			
			int id1 = res.getInt("id");
			String name = res.getString("name");
			int age = res.getInt("age");
			String course = res.getString("course");
			int mark = res.getInt("marks");
			
			System.out.println("Id: "+id1);
			System.out.println("name: "+name);
			System.out.println("age: "+age);
			System.out.println("course: "+course);
			System.out.println("makrs: "+mark);
			
		}
		
		
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
	}
	

	
	public void updateStudent() {

		System.out.println("enter id");
		int id = sc.nextInt();
		
		
		try {
			
			String query = "UPDATE STUDENT SET NAME = ? , AGE = ?, COURSE = ?, MARKS = ? WHERE ID = ?";
			
			pre = con.prepareStatement(query);
			
			System.out.println("enter updated name");
			String name = sc.next();
			
			System.out.println("enter updated age");
			int age = sc.nextInt();
			
			System.out.println("enter updated course");
			String course = sc.next();
			
			System.out.println("enter updated mark");
			int mark = sc.nextInt();
			
			
			pre.setString(1, name);
			pre.setInt(2, age);
			pre.setString(3, course);
			pre.setInt(4, mark);
			pre.setInt(5, id);
			
			int affect = pre.executeUpdate();
			
			if(affect > 0) {
				
				System.out.println("updaet successful");
				
			}else {
				
				System.out.println("not update ");
				
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
		
		
	}
	
	
	public void deleteStudent() {
		
		System.out.println("enter id");
		int id = sc.nextInt();
		
		try {
			
			String query = "DELETE FROM STUDENT WHERE ID = ?";
			
			pre = con.prepareStatement(query);
			
			pre.setInt(1, id);
			
			int affct = pre.executeUpdate();
			
			if(affct > 0) {
				
				System.out.println("data delete ");
				
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	
	public void countStudent() {
		
		try {
			
			String query = "SELECT COUNT(ID) FROM STUDENT";

			pre = con.prepareStatement(query);
			
			ResultSet res = pre.executeQuery();
			
			if(res.next()) {
				
				int id = res.getInt("id");
				
				System.out.println("count: "+id);
				
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	
	
	public void topperStudent() {
		
	try {
		
		String query = "SELECT MAX(marks) FROM STUDENT";
		
		pre = con.prepareStatement(query);
		
		ResultSet res = pre.executeQuery();
		
		if(res.next()) {
			
			int mark = res.getInt("marks");
			
			System.out.println("Topper: "+mark);
			
		}
		
	}catch(SQLException e) {
		
		e.printStackTrace();
		
	}
		
	}
	
	
	public void avgStudent() {
		
		try {
			
			String query = "SELECT AVG(marks) FROM STUDENT";
			
			pre = con.prepareStatement(query);
			
			ResultSet res = pre.executeQuery();
			
			if(res.next()) {
				
				int mark = res.getInt("marks");
				
				System.out.println("Avg mark: "+mark);
				
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	
	
}      
