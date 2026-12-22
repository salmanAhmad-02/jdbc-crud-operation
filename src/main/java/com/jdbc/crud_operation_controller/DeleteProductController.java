package com.jdbc.crud_operation_controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.crud_operation_connection.BuildConnectionToDataBase;

public class DeleteProductController {
	
	public static void main(String[] args) {

		Connection connection = null;

		try {
			// Make Connection
			connection = BuildConnectionToDataBase.makeMyDatabaseConnection();

			// Create Statement
			Statement statement = connection.createStatement();

			// Static Query
			String deleteProductQuery = "DELETE FROM products WHERE id = 103";
			
			// Execute Query
			int affected = statement.executeUpdate(deleteProductQuery);
			
			if(affected > 0 ) {
				System.out.println("Product Deleted Successfully.");
			}
			else {
				System.err.println("Product not exist !");
			}

		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		} finally {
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
