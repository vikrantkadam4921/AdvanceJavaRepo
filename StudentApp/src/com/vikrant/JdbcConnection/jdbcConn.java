package com.vikrant.JdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcConn {

    private static final String url = "jdbc:mysql://localhost:3306/29aug";
     private static final String username = "root";
      private static final String password = "root";

    public static Connection getConnection() {
        
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url,username,password); 
        } catch (ClassNotFoundException |SQLException  e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return con;
    }
}
