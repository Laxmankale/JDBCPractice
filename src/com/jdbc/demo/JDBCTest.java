package com.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCTest {

	public static void main(String[] args) {
		try {
			// Connection details
			String url = "jdbc:mysql://localhost:3306/testdb";
			String user = "root";
			String pass = "root";

			// connection

			Connection con = DriverManager.getConnection(url, user, pass);
			System.out.println("Connected");

			// SQl Query
			String sql = "INSERT INTO users (id, name) VALUES (?,?)";

			// PreparedStatement
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, 1);
			ps.setString(2, "Lucky");

			// Execute Query
			int rows = ps.executeUpdate();
			System.out.println(rows + " row inserted.");

			// Close Connection
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
