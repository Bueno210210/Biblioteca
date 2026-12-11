package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author pedro
 */
public class DbConnection {
   private static final String URL = "jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimeZone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Senha#123";
    
    public static Connection getConexao() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}