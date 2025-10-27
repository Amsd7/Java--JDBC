package jdbc2;

public class Step1 {
	public static void main(String[] Args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver is loaded");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
