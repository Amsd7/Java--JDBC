package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Step4_3 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection(url);
			Statement st=con.createStatement();
			String sql = "INSERT INTO student(name) VALUES('hardik')";

			//String sql1="select * from student";//Shows error
			int result=st.executeUpdate(sql);
			System.out.println(result);
			con.close();			
			}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
