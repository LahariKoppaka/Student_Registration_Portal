package com.model.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDao {
	String url = "jdbc:mysql://localhost:3306/studentdb?allowPublicKeyRetrieval=true&useSSL=false"; // database
	// details
	String username = "root"; // MySQL credentials
	String password = "root";
	Connection con = null;

	public LoginDao() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url, username, password);
	}
	
	public ResultSet validateCredentials(String Uid) throws SQLException {

		ResultSet rs = null;
		String credosQuery = "SELECT * from loginCredentials where Uid=?;";

		PreparedStatement ps = con.prepareStatement(credosQuery);
		ps.setString(1, Uid);

		rs = ps.executeQuery();

		return rs;
	}
}