package com.event.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	 private static Connection con;
	 private DBUtil() {
		 try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "EVENT_USER", "EVENT_PWD");
				System.out.println("DB connected Successfully");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	 }
	public static Connection getDBConnection() {
		if(con == null) {
			new DBUtil();
		}
		return con;
	}
}
