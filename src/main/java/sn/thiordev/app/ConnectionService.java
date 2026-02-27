package sn.thiordev.app;

import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionService {
    static java.sql.Connection conn;

    public static java.sql.Connection getConnection() {
        try{
            String url = "jdbc:mysql://localhost:3306/bank";
            String mysqlJDBCDriver = "com.mysql.cj.jdbc.Driver";
            String user = "root";
            String pass ="";
            Class.forName(mysqlJDBCDriver);
            conn = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return conn;
    }
}
