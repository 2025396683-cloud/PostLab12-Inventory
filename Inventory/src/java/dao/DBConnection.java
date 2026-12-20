/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author Gunn
 */
import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DBConnection {

    public static Connection getConnection()
            throws NamingException, SQLException {

        InitialContext ctx = new InitialContext();

        DataSource ds = (DataSource)
                ctx.lookup("jdbc/customers");

        return ds.getConnection();
    }
}
