package com.jdbc.crud_operation_controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.crud_operation_connection.BuildConnectionToDataBase;

public class InsertProductController {
	
	public static void main(String[] args) {

		Connection connection = null;
		
		try {
			//Make Connection
			connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
			
			//Create Statement
			Statement statement = connection.createStatement();
			String insertProductQuery = "insert into products(id,name,stock,price) values(104,'Printer',6,9000)";
			
			//Execute Query
			int a = statement.executeUpdate(insertProductQuery);
			
			String msg = a != 0 ? "Data Inserted Successfully" : "Something went wrong !";
			
			System.out.println(msg);
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
		finally {
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

	}
}