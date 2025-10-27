package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;

public class Step5_2 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		try{
			Class.forName(driver);
		}
		catch(ClassNotFoundException e){
			e.printStackTrace();
		}
		try(Connection con=DriverManager.getConnection(url)){
			System.out.println("connection created");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}













