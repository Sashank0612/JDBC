package jdbc;
import java.sql.*;
public class insert {
	public static void main(String[] args) {
		// JDBC URL, username and password of your DB
		String url = "jdbc:mysql://localhost:3306/stud11"; 
		String user = "root"; // your DB username
		String password = "Sharda@123"; // your DB password

		// SQL query for inserting data
		String insertQuery = "INSERT INTO student (student_id, name, email) VALUES (?, ?, ?)";

		// Use try-with-resources to automatically close connections
		try (Connection con = DriverManager.getConnection(url, user, password);
				PreparedStatement pst = con.prepareStatement(insertQuery)) {

			// Row 1
			pst.setInt(1, 1);
			pst.setString(2, "yashwanth");
			pst.setString(3, "yashwanthsai@gmail.com");
			pst.executeUpdate();

			// Row 2
			pst.setInt(1, 2);
			pst.setString(2, "Sashank");
			pst.setString(3, "sashankkanakala@gmail.com");
			pst.executeUpdate();

			// Row 3
			pst.setInt(1, 3);
			pst.setString(2, "srinivas");
			pst.setString(3, "kansri2012@gmail.com");
			pst.executeUpdate();

			// Row 4
			pst.setInt(1, 4);
			pst.setString(2, "kalyani");
			pst.setString(3, "kanakalakalyani@gmail.com");
			pst.executeUpdate();

			pst.setInt(1, 5);
			pst.setString(2, "kalyan");
			pst.setString(3, "kanakala@gmail.com");
			pst.executeUpdate();

			System.out.println("Data inserted successfully!");

		} catch (SQLException e) {
			System.out.println("Error inserting data: " + e.getMessage());
		}
	}
}


