package jdbc;
import java.sql.*;
public class connect {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";  // your database name
		String user = "root";   
		String pass = "Sharda@123";  

		try {
			// Load the MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Create a connection
			Connection con = DriverManager.getConnection(url, user, pass);
			System.out.println("Connection successful!");
			con.close();
		} 
		catch (ClassNotFoundException e) {
			System.out.println(" Driver not found: " + e.getMessage());
		} 
		catch (SQLException e) {
			System.out.println(" Database error: " + e.getMessage());
		}
	}
}




