package com.jdbc.crud_operation_connection;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class BuildConnectionToDataBase {

	public static Connection makeMyDatabaseConnection()
	        throws ClassNotFoundException, SQLException, IOException {

	    // Step 1: Load and register the MySQL JDBC driver.
	    // This makes the driver available to DriverManager
	    // for establishing database connections.
	    Class.forName("com.mysql.cj.jdbc.Driver");

	    // Step 2: Create a Properties object.
	    // It stores configuration data in key-value pairs.
	    Properties properties = new Properties();

	    // Step 3: Load the db.properties file from the class path.
	    // try-with-resources automatically closes the InputStream
	    // after the properties have been loaded.
	    try (InputStream input = BuildConnectionToDataBase.class
	            .getClassLoader()
	            .getResourceAsStream("db.properties")) {

	        // Check whether the properties file was found.
	        // If not, throw an exception instead of trying to load null.
	        if (input == null) {
	            throw new FileNotFoundException("db.properties not found");
	        }

	        // Load all key-value pairs from the properties file.
	        properties.load(input);
	    }

	    // Step 4: Retrieve database configuration using property keys.
	    // These values are maintained separately from Java source code.
	    String url = properties.getProperty("db.url");
	    String username = properties.getProperty("db.username");
	    String password = properties.getProperty("db.password");

	    // Step 5: Establish and return the database connection.
	    // DriverManager uses the URL and credentials to connect to MySQL.
	    return DriverManager.getConnection(url, username, password);
	}
}
