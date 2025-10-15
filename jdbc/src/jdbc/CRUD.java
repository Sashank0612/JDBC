package jdbc;
import java.sql.*;
public class CRUD {
	public static void main(String[] args) {
		// Database connection details
		String url = "jdbc:mysql://localhost:3306/testdb"; 
		String user = "root";  
		String pass = "Sharda@123"; 

		try (
				// Step 1: Establish the connection
				Connection con = DriverManager.getConnection(url, user, pass);

				// Step 2: Create a statement
				Statement stmt = con.createStatement();
				) {
			System.out.println(" Connected to database successfully!");

			String createTable = "CREATE TABLE IF NOT EXISTS students (" +
					"id INT AUTO_INCREMENT PRIMARY KEY, " +
					"name VARCHAR(50), " +
					"age INT)";
			stmt.executeUpdate(createTable);
			System.out.println("Table 'students' created or already exists.");

			String insertQuery = "INSERT INTO students (name, age) VALUES ('Sashank', 22), ('Sai', 21), ('harish', 24)";
			int rowsInserted = stmt.executeUpdate(insertQuery);
			System.out.println(" Rows inserted: " + rowsInserted);

			String updateQuery = "UPDATE students SET age = 25 WHERE name = 'Bob'";
			int rowsUpdated = stmt.executeUpdate(updateQuery);
			System.out.println("Rows updated: " + rowsUpdated);

			String deleteQuery = "DELETE FROM students WHERE name = 'Alice'";
			int rowsDeleted = stmt.executeUpdate(deleteQuery);
			System.out.println("Rows deleted: " + rowsDeleted);

			String selectQuery = "SELECT * FROM students";
			ResultSet rs = stmt.executeQuery(selectQuery);

			System.out.println("\n Students Table Data:");
			System.out.println("-----------------------");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " +
						rs.getString("name") + " | " +
						rs.getInt("age"));
			}

		} catch (SQLException e) {
			System.out.println(" Database error: " + e.getMessage());
		}
	}
}


