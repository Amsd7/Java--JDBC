package jdbc2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Step3 {

	public static void main(String[] args) {
		
		try {
			
			FileInputStream fin=new FileInputStream("first.properties");
			Properties properties=new Properties();
			properties.load(fin);
			Class.forName("com.mysql.cj.jdbc.Driver");
//			String driver=properties.getProperty("driver");
//			Class.forName(driver);
			String url=properties.getProperty("url");
			Connection con=DriverManager.getConnection(url,properties);
			System.out.println(con);
			System.out.println("connection created");
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
