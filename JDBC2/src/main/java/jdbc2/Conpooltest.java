package jdbc2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Conpooltest {

	public static void main(String[] args) {
		Connection con=Conpool.giveConnection();
		try
		{
			Statement st=con.createStatement();
			String sql="insert into student(name) values('pqr')";
			int update=st.executeUpdate(sql);
			System.out.println("added");
			Conpool.SubmitConnection(con);
			System.out.println("saved");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
