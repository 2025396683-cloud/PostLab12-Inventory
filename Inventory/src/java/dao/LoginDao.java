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

import bean.LoginBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDao {

    public String authenticateUser(LoginBean loginBean) {

        String userName = loginBean.getUsername();
        String password = loginBean.getPassword();

        String sql = "SELECT USERNAME, PASSWORD FROM APP.USERS "
                   + "WHERE USERNAME = ? AND PASSWORD = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setString(1, userName);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return "SUCCESS";
                }
            }

        } catch (SQLException e) {
            return "Database error: " + e.getMessage();

        } catch (Exception e) {
            return "Connection error: " + e.getMessage();
        }

        return "Invalid user credentials";
    }
}
