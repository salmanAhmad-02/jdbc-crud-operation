package com.jdbc.crud_operation_controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.crud_operation_connection.BuildConnectionToDataBase;

public class UpdateProductController {

	public static void main(String[] args) {

		Connection connection = null;

		try {
			// Make Connection
			connection = BuildConnectionToDataBase.makeMyDatabaseConnection();

			// Create Statement
			Statement statement = connection.createStatement();

			// Static Query
			String updateProductQuery = "UPDATE products SET name='Monitor',price = 18000 WHERE id = 103";

			// Execute Query
			int a = statement.executeUpdate(updateProductQuery);

			String msg = a != 0 ? "Data Updated Successfully" : "Something went wrong !";

			System.out.println(msg);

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
