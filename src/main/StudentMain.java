package main;


import java.util.Scanner;

import connection.JdbcStart;
import dao.StudentDao;

public class StudentMain {

	public static void main(String[] args)  {
		
	JdbcStart js = new JdbcStart();
Scanner sc = new Scanner(System.in);
	
		StudentDao sd = new StudentDao(	js.myConecction(), sc);
		
		sd.menu();

	}

}
