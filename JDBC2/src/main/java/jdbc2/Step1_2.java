package jdbc2;

import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.jdbc.Driver;

public class Step1_2 {

	public static void main(String[] args) throws SQLException  {
		Driver mydriver=new com.mysql.jdbc.Driver();
		try {
			DriverManager.registerDriver(mydriver);
			System.out.println("Driver is registered");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
