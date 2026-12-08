package AdvanceTrainingInstitute.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/training_institute_db";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                URL, USERNAME, PASSWORD
        );
    }
}
