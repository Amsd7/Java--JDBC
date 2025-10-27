package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Drive1 {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbcexample";
		String user="root";
		String password="root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("class is loaded");
			
			Connection con=DriverManager.getConnection(url,user,password);
			System.out.println("connection is created");
			
			Statement s=con.createStatement();
			System.out.println("Statement is created");
			
			//String sl="Update Student set name='vidhi' where id='112'";
			//String sl="Delete from student where id='111'";
			String sql="select * from student";
			//boolean sl2=s.execute(sl);
			ResultSet rs=s.executeQuery(sql);
			//if(sl2==true) {
				//ResultSet rs =s.getResultSet();
			
			while(rs.next()) {
				int id1=rs.getInt(1);
				String name1=rs.getString(2);
				System.out.println(id1);
				System.out.println(name1);
			}
			
			
			System.out.println("Saved");
			
			con.close();
			System.out.println("connection closed");
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
