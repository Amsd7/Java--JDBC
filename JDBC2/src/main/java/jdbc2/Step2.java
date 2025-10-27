package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Step2 {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample";
		String user="root";
		String pass="root";
		String Driver="com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(Driver);
			System.out.println("class loaded");
			Connection con=DriverManager.getConnection(url,user,pass);
			System.out.println("Connection created");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
