package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Step2_2 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url);
			System.out.println(con);
			System.out.println("Connection  created");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
