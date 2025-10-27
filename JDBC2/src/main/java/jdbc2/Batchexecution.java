package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Batchexecution {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root";
		String driver="com.mysql.cj.jdbc.Driver";
		Connection con =null;
		try {
			Class.forName(driver);
			con=DriverManager.getConnection(url);
			Statement st=con.createStatement();
			String s1="insert into student(name) values('bhakti')";
			String s2="insert into student(name) values('akanksha')";
			String s3="update student set name='kaveri' where id=150007";
			st.addBatch(s1);
			st.addBatch(s2);
			st.addBatch(s3);
			int[] result=st.executeBatch();
			System.out.println("executed");
			System.out.println("affected rows");
			for(int i=0;i<result.length;i++) {
				System.out.println(result[i]);
			}
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			try {
				if(con!=null) {
					con.close();
					System.out.println("closed");
				}
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}

	}

}
