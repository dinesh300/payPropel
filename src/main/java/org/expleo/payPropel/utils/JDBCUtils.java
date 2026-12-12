package org.expleo.payPropel.utils;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;

public class JDBCUtils {

	private static final String URL_KEY = "PAYPROPEL_DB_URL";
	private static final String USER_KEY = "PAYPROPEL_DB_USER";
	private static final String PASSWORD_KEY = "PAYPROPEL_DB_PASSWORD";

	/**
	 * Reads a setting from the JVM system property first, then from the environment
	 * variable of the same name. Fails if neither is set: there is no default.
	 */
	private static String requireSetting(String key) {
		String value = System.getProperty(key);
		if (value == null || value.isEmpty()) {
			value = System.getenv(key);
		}
		if (value == null || value.isEmpty()) {
			throw new IllegalStateException("Missing database setting '" + key
					+ "'. Set it as an environment variable or as a JVM system property (-D" + key + "=...).");
		}
		return value;
	}

	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection(requireSetting(URL_KEY), requireSetting(USER_KEY),
					requireSetting(PASSWORD_KEY));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
	}

	public static void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {
				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();
				}
			}
		}
	}

	public static Date getSQLDate(LocalDate date) {
		return java.sql.Date.valueOf(date);
	}

	public static LocalDate getUtilDate(Date sqlDate) {
		return sqlDate.toLocalDate();
	}
}
