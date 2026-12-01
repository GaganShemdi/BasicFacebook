package com.facebook.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDatabaseConnection {
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebookdatabase","root","Gagan@2004");
		} catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
		
	}
}
