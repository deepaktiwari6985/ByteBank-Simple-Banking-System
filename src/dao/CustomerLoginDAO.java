package dao;

import model.CustomerLogin;
import util.DBConnection;

import java.sql.*;

public class CustomerLoginDAO {

    // REGISTER CUSTOMER

    public boolean registerCustomer(CustomerLogin login) {

        String sql =
                "INSERT INTO customer_login(account_id, username, password) " +
                "VALUES (?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setLong(1, login.getAccountId());
            ps.setString(2, login.getUsername());
            ps.setString(3, login.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // LOGIN

    public CustomerLogin login(String username,
                               String password) {

        String sql =
                "SELECT * FROM customer_login " +
                "WHERE username=? AND password=?";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                CustomerLogin login =
                        new CustomerLogin();

                login.setId(rs.getInt("id"));

                login.setAccountId(
                        rs.getLong("account_id")
                );

                login.setUsername(
                        rs.getString("username")
                );

                login.setPassword(
                        rs.getString("password")
                );

                return login;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}
