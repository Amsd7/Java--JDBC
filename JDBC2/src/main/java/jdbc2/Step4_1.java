package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Step4_1 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(driver);
			Connection con=DriverManager.getConnection(url);
			Statement st=con.createStatement();
			String sql="insert into student(name) values('kirtiee')";


			String sql1="Select * from Student";
			System.out.println(st.execute(sql));
			System.out.println(st.execute(sql1));
			boolean s=st.execute(sql);
			if(s==true) {
			ResultSet rs=st.getResultSet();
			while(rs.next()) {
				//rs.getInt(1);
				rs.getString(2);
			}
			}
			con.close();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	

	}

}
