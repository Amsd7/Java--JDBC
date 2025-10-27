package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Step5_1 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		Connection con=null;
		try {
			Class.forName(driver);
			con=DriverManager.getConnection(url);
			System.out.println("connection created");
			Statement st=con.createStatement();
			String sql = "INSERT INTO student(name) VALUES('sagar')";
			st.execute(sql);
			System.out.println("executed");
;		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		finally{
			try {if(con!=null)
			{
				con.close();
				System.out.println("connection closed");
			}}
			catch(SQLException e) {
				e.printStackTrace();
			}
			}
		
	}
}
