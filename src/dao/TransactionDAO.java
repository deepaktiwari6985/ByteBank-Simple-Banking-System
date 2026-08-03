package dao;

import model.Transaction;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // =========================
    // ADD TRANSACTION
    // =========================

    public boolean addTransaction(
            long accountId,
            String type,
            double amount
    ) {

        String sql =
                "INSERT INTO transactions(account_id, type, amount) " +
                "VALUES (?, ?, ?)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setLong(
                    1,
                    accountId
            );

            ps.setString(
                    2,
                    type
            );

            ps.setDouble(
                    3,
                    amount
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // FUND TRANSFER
    // =========================

    public boolean transferFunds(
            long fromAccountId,
            long toAccountId,
            double amount
    ) {

        Connection con = null;

        try {

            // =========================
            // VALIDATIONS
            // =========================

            if (fromAccountId == toAccountId) {

                return false;
            }

            if (amount <= 0) {

                return false;
            }

            con =
                    DBConnection.getConnection();

            con.setAutoCommit(false);

            // =========================
            // CHECK SENDER BALANCE
            // =========================

            String checkSql =
                    "SELECT balance FROM accounts " +
                    "WHERE account_id=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setLong(
                    1,
                    fromAccountId
            );

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                con.rollback();

                return false;
            }

            double balance =
                    rs.getDouble("balance");

            if (balance < amount) {

                con.rollback();

                return false;
            }

            // =========================
            // CHECK RECEIVER EXISTS
            // =========================

            String receiverSql =
                    "SELECT account_id FROM accounts " +
                    "WHERE account_id=?";

            PreparedStatement receiverPs =
                    con.prepareStatement(receiverSql);

            receiverPs.setLong(
                    1,
                    toAccountId
            );

            ResultSet receiverRs =
                    receiverPs.executeQuery();

            if (!receiverRs.next()) {

                con.rollback();

                return false;
            }

            // =========================
            // DEDUCT SENDER BALANCE
            // =========================

            String deductSql =
                    "UPDATE accounts " +
                    "SET balance = balance - ? " +
                    "WHERE account_id=?";

            PreparedStatement deductPs =
                    con.prepareStatement(deductSql);

            deductPs.setDouble(
                    1,
                    amount
            );

            deductPs.setLong(
                    2,
                    fromAccountId
            );

            deductPs.executeUpdate();

            // =========================
            // ADD RECEIVER BALANCE
            // =========================

            String addSql =
                    "UPDATE accounts " +
                    "SET balance = balance + ? " +
                    "WHERE account_id=?";

            PreparedStatement addPs =
                    con.prepareStatement(addSql);

            addPs.setDouble(
                    1,
                    amount
            );

            addPs.setLong(
                    2,
                    toAccountId
            );

            addPs.executeUpdate();

            // =========================
            // TRANSACTION HISTORY
            // =========================

            String transactionSql =
                    "INSERT INTO transactions(account_id, type, amount) " +
                    "VALUES (?, ?, ?)";

            // SENDER HISTORY

            PreparedStatement senderTransaction =
                    con.prepareStatement(transactionSql);

            senderTransaction.setLong(
                    1,
                    fromAccountId
            );

            senderTransaction.setString(
                    2,
                    "TRANSFER_SENT"
            );

            senderTransaction.setDouble(
                    3,
                    amount
            );

            senderTransaction.executeUpdate();

            // RECEIVER HISTORY

            PreparedStatement receiverTransaction =
                    con.prepareStatement(transactionSql);

            receiverTransaction.setLong(
                    1,
                    toAccountId
            );

            receiverTransaction.setString(
                    2,
                    "TRANSFER_RECEIVED"
            );

            receiverTransaction.setDouble(
                    3,
                    amount
            );

            receiverTransaction.executeUpdate();

            // =========================
            // COMMIT
            // =========================

            con.commit();

            return true;

        } catch (Exception e) {

            try {

                if (con != null) {

                    con.rollback();
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);

                    con.close();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }

        return false;
    }

    // =========================
    // GET ACCOUNT TRANSACTIONS
    // =========================

    public List<Transaction> getTransactions(
            long accountId
    ) {

        List<Transaction> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM transactions " +
                "WHERE account_id=? " +
                "ORDER BY date DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setLong(
                    1,
                    accountId
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Transaction t =
                        new Transaction(
                                rs.getInt("id"),
                                rs.getLong("account_id"),
                                rs.getString("type"),
                                rs.getDouble("amount"),
                                rs.getTimestamp("date")
                                        .toLocalDateTime()
                        );

                list.add(t);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // GET ALL TRANSACTIONS
    // =========================

    public List<Transaction> getAllTransactions() {

        List<Transaction> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM transactions " +
                "ORDER BY date DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                Transaction t =
                        new Transaction(
                                rs.getInt("id"),
                                rs.getLong("account_id"),
                                rs.getString("type"),
                                rs.getDouble("amount"),
                                rs.getTimestamp("date")
                                        .toLocalDateTime()
                        );

                list.add(t);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // TOTAL TRANSACTIONS
    // =========================

    public int getTotalTransactions() {

        int count = 0;

        String sql =
                "SELECT COUNT(*) FROM transactions";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            if (rs.next()) {

                count =
                        rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return count;
    }
}