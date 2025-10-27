package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Step3_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcexample?user=root&password=root");
	String sql="insert into student values(?,?)";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setInt(1,113);
	ps.setString(2,"akanksha");
	ps.execute();
	System.out.println("data is inserted");
	con.close();
	System.out.println("connection closed");
}
catch(ClassNotFoundException e) {
	e.printStackTrace();
}
catch(SQLException e) {
	e.printStackTrace();
}
}

}
