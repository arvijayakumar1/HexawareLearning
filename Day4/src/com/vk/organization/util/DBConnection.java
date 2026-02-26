package com.vk.organization.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static Connection getConnection() throws SQLException {
		// Simulate getting a database connection
		System.out.println("Getting database connection...");
		
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/orderms", "root", "recvijay");
	}
}
