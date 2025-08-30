package grocersgarden;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class App {

	int localTruth = 1;

	// Helper method to print messages
	private static void print(String message) {
		System.out.println(message);
	}

	public static void main(String[] args) throws Exception {
		String url = "jdbc:sqlite:grocers_garden.db";

		try (Connection conn = DriverManager.getConnection(url)) {
			if (conn != null) {
				print("Connected to the database successfully.");
				print(conn.getMetaData().toString());
			}
		} catch (SQLException e) {
			print("Connection failed: " + e.getMessage());
		}
	}
}
