package com.jdbc.crud_operation_controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.crud_operation_connection.BuildConnectionToDataBase;

public class DisplayProductsController {

	public static void main(String[] args) {

		Connection connection = null;

		try {
			// Make Connection
			connection = BuildConnectionToDataBase.makeMyDatabaseConnection();

			// Create Statement
			Statement statement = connection.createStatement();

			// Static Query
			String displayProductQuery = "SELECT * FROM products";

			// Execute Query
			ResultSet resultSet = statement.executeQuery(displayProductQuery);

			while (resultSet.next()) {

				System.out.println(resultSet.getInt("id"));
				System.out.println(resultSet.getString("name"));
				System.out.println(resultSet.getInt("stock"));
				System.out.println(resultSet.getInt("price"));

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
