package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class JdbcStart {
	
	Connection con;
	
	public Connection myConecction() {
		
		final String url = "jdbc:mysql://localhost:3306/Studentdb"; 
		
		  final String username = "root";
		
		  final String password = "Abhi@d123";
		  
		  try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection(url, username, password);
			

			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		
		return con;
	}
	

	

}
