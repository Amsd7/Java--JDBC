package Jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class J1 {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample";
		String user="root";
		String password="root";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");
			
			Connection con=DriverManager.getConnection(url,user,password);
			System.out.println("connection created");
			
			Statement s=con.createStatement();
			System.out.print("Statement created");
			String sl = "Insert into student values('111','lmn')";
			
			s.execute(sl);
			System.out.println("Saved");
			
			con.close();
			System.out.println("Connection closed");
			
		}
			catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
				
				
			}
	}