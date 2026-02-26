package com.vk.organization.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.vk.organization.model.Order;
import com.vk.organization.util.DBConnection;

public class OrderDAO {
	public static void saveOrder(Order order) {
		String sql = "INSERT INTO orders (username, product, quantity) VALUES (?, ?, ?)";
		try
		{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, order.getUsername());
			pstmt.setString(2, order.getProduct());
			pstmt.setInt(3, order.getQuantity());
			pstmt.executeUpdate();
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
