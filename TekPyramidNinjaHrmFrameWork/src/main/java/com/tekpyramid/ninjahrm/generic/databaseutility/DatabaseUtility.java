package com.tekpyramid.ninjahrm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DatabaseUtility {
	Connection conekt;
	ResultSet resultset;
	int result;

	public void getDbConnection(String url, String userName, String password) throws SQLException {
		try {

			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			conekt = DriverManager.getConnection(url, userName, password);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public ResultSet executeSelectQuery(String query) throws SQLException {
		try {
			Statement state = conekt.createStatement();
			resultset = state.executeQuery(query);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultset;
	}
	public int executeNonSelectQuery(String query) {
		      try {
				Statement state = conekt.createStatement();
				result= state.executeUpdate(query);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		      return result;
		}
	public void closeDbConnection() throws SQLException {
		try{
			conekt.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		}
	}
