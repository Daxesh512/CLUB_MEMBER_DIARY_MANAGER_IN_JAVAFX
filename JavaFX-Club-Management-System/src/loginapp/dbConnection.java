package loginapp;

import java.sql.*;

public class dbConnection {
    private static final String USERNAME = "dbuser" ;
    private static final String PASSWORD = "dbpassword" ;
    private static final String CONN = "jdbc:mysql://localhost/login" ;
    public static Connection getConnection()throws Exception{
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection("jdbc:sqlite:ClubManagement.db");
        }catch(Exception e){
            return null;
        }
    }
}
