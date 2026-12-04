package q3.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conectionn {
	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3305/db67", "root", "bappi");
			System.out.println("db connection log");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			System.out.println(e);
		}

		return connection;

	}
	
}
