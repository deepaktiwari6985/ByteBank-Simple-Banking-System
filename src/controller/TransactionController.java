package controller;

import dao.AccountDAO;
import dao.TransactionDAO;
import model.Account;
import model.Transaction;
import util.AlertUtil;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class TransactionController {

    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    // Deposit
    public boolean deposit(long accountId, double amount) {

        try {

            Account account = accountDAO.getAccountById(accountId);

            if (account == null) {
                AlertUtil.showError("Account Not Found");
                return false;
            }

            double newBalance = account.getBalance() + amount;

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance=? WHERE account_id=?"
            );

            ps.setDouble(1, newBalance);
            ps.setLong(2, accountId);

            int updated = ps.executeUpdate();

            if (updated > 0) {

                transactionDAO.addTransaction(
                        accountId,
                        "Deposit",
                        amount
                );

                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Debit
    public boolean debit(long accountId, double amount) {

        try {

            Account account = accountDAO.getAccountById(accountId);

            if (account == null) {
                AlertUtil.showError("Account Not Found");
                return false;
            }

            if (account.getBalance() < amount) {
                AlertUtil.showError("Insufficient Balance");
                return false;
            }

            double newBalance = account.getBalance() - amount;

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance=? WHERE account_id=?"
            );

            ps.setDouble(1, newBalance);
            ps.setLong(2, accountId);

            int updated = ps.executeUpdate();

            if (updated > 0) {

                transactionDAO.addTransaction(
                        accountId,
                        "Debit",
                        amount
                );

                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Transaction History
    public List<Transaction> getTransactions(long accountId) {
        return transactionDAO.getTransactions(accountId);
    }
}