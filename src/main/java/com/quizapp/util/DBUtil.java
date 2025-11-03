
package com.quizapp.util;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBUtil {
    private static final Logger logger = Logger.getLogger(DBUtil.class.getName());

    public static Connection getConnection() {
        Connection con = null;
        try {
            Properties pros = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/db.properties");
            pros.load(fis);

            String driver = pros.getProperty("db.driver");
            String url = pros.getProperty("db.url");
            String user = pros.getProperty("db.user");
            String password = pros.getProperty("db.password");

            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
            logger.info("Database Connected Successfully");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to connect to database", e);
        }
        return con;
    }
}
