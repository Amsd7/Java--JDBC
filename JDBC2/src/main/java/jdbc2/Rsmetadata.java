package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class Rsmetadata {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root");
		Statement st=con.createStatement();
		String sql="Select * from student";
		ResultSet rs=st.executeQuery(sql);
		ResultSetMetaData rm=rs.getMetaData();
		System.out.println(rm.getColumnCount());
		System.out.println(rm.getColumnName(2));
		System.out.println(rm.getColumnType(2));
		System.out.println(rm.getTableName(1));
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
