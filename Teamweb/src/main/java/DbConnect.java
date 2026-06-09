package om.jva.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import java.sql.DriverManager;

public class DbConnect {

	static Connection connection=null;
		public static Connection getConnection() {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/DBtest","root","root")	;		
		} 
		catch (Exception e) {
			System.out.println(e);
		}
		return connection;
	}
}