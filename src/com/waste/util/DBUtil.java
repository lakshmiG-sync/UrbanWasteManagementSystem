package com.waste.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtil {
	public static Connection con=null;
	static{
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
			String uname="waste_user";
			String password="waste_pwd";
			con=DriverManager.getConnection(url,uname,password);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static Connection getDBConnection() throws SQLException{
		return con;
	}
}
