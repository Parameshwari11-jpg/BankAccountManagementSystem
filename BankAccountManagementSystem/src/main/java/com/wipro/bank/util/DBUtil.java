package com.wipro.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	public static Connection getConnection()
	{
		Connection con = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
			String user="bank";
			String pass="bank123";
			con = DriverManager.getConnection(url,user,pass);
			return con;
		}
		catch(ClassNotFoundException|SQLException e)
		{
			System.out.println(e);
			return null;
		}
	}
}
