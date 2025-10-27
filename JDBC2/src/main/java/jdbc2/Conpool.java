package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Conpool {
	private static String url="jdbc:mysql://localhost:3306/jdbcexample";
	private static String username="root";
	private static String password="root";
	private static String driver="com.mysql.cj.jdbc.Driver";
	private static List<Connection> connectionpool=new ArrayList<Connection>();
	private static final int pool_size=5;
	
	static {
		try {
			Class.forName(driver);
			for(int i=0;i<pool_size;i++) {
				Connection con= createConnection();
				connectionpool.add(con);
			}
		}
			catch(ClassNotFoundException e) {
				e.printStackTrace();
			}
	}
		
		
			public static Connection createConnection() {
				Connection con =null;
				try{
					con=DriverManager.getConnection(url,username,password);
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
				return con;
				}
			public static Connection giveConnection()
			{
				if(!connectionpool.isEmpty())
				{
					return connectionpool.remove(0);
				}
				else{
					Connection con=createConnection();
					return con;
				}
				}
				public static void SubmitConnection(Connection con)
				{
					if(connectionpool.size()<pool_size)
					{
						connectionpool.add(con);
					}
					else
					{
						try
						{
							con.close();
						}
						catch(SQLException e) {
							e.printStackTrace();
						}
					}
					
				}
			}
