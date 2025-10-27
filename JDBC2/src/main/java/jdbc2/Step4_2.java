package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Step4_2 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(driver);
			Connection con=DriverManager.getConnection(url);
			Statement st=con.createStatement();
			//String sql="insert into student(name) values('hardik')";//shows error
			String sql1="Select * from Student";
			//ResultSet rs=st.executeQuery(sql);
			ResultSet rs=st.executeQuery(sql1);
			while(rs.next()) {
				System.out.println(rs.getString(2));
			}
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
