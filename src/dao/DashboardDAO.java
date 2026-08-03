package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    // Total Accounts
    public int getTotalAccounts() {

        String sql = "SELECT COUNT(*) FROM accounts";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // New Accounts Today
    public int getTodayAccounts() {

        String sql = """
                SELECT COUNT(*)
                FROM accounts
                WHERE DATE(created_at) = CURDATE()
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Transactions Today
    public int getTodayTransactions() {

        String sql = """
                SELECT COUNT(*)
                FROM transactions
                WHERE DATE(date) = CURDATE()
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Total Balance In Bank
    public double getTotalBankBalance() {

        String sql = "SELECT SUM(balance) FROM accounts";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Total Deposits Today
    public double getTodayDeposits() {

        String sql = """
                SELECT SUM(amount)
                FROM transactions
                WHERE type='Deposit'
                AND DATE(date)=CURDATE()
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Total Debits Today
    public double getTodayDebits() {

        String sql = """
                SELECT SUM(amount)
                FROM transactions
                WHERE type='Debit'
                AND DATE(date)=CURDATE()
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Account Creation Trend Data
    public int getAccountsCreatedByMonth(int month) {

        String sql = """
                SELECT COUNT(*)
                FROM accounts
                WHERE MONTH(created_at)=?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, month);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Transaction Trend Data
    public int getTransactionsByMonth(int month) {

        String sql = """
                SELECT COUNT(*)
                FROM transactions
                WHERE MONTH(date)=?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, month);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // System Status
    public String getSystemStatus() {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null && !con.isClosed()) {
                return "ACTIVE";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "OFFLINE";
    }
}