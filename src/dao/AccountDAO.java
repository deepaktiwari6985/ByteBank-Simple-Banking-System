package dao;

import model.Account;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    // =========================
    // SAVE ACCOUNT
    // =========================

    public boolean saveAccount(Account account) {

        String sql =
                "INSERT INTO accounts " +
                "(account_id,name,dob,gender,phone,address,id_proof,balance) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setLong(
                    1,
                    account.getAccountId()
            );

            ps.setString(
                    2,
                    account.getName()
            );

            ps.setDate(
                    3,
                    Date.valueOf(account.getDob())
            );

            ps.setString(
                    4,
                    account.getGender()
            );

            ps.setString(
                    5,
                    account.getPhone()
            );

            ps.setString(
                    6,
                    account.getAddress()
            );

            ps.setString(
                    7,
                    account.getIdProof()
            );

            ps.setDouble(
                    8,
                    account.getBalance()
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // GET ACCOUNT BY ID
    // =========================

    public Account getAccountById(long accountId) {

        String sql =
                "SELECT * FROM accounts " +
                "WHERE account_id=?";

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

            if (rs.next()) {

                Account account =
                        new Account();

                account.setAccountId(
                        rs.getLong("account_id")
                );

                account.setName(
                        rs.getString("name")
                );

                account.setDob(
                        rs.getDate("dob")
                                .toLocalDate()
                );

                account.setGender(
                        rs.getString("gender")
                );

                account.setPhone(
                        rs.getString("phone")
                );

                account.setAddress(
                        rs.getString("address")
                );

                account.setIdProof(
                        rs.getString("id_proof")
                );

                account.setBalance(
                        rs.getDouble("balance")
                );

                return account;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // =========================
    // GET ALL ACCOUNTS
    // =========================

    public List<Account> getAllAccounts() {

        List<Account> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM accounts " +
                "ORDER BY account_id DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                Account account =
                        new Account();

                account.setAccountId(
                        rs.getLong("account_id")
                );

                account.setName(
                        rs.getString("name")
                );

                account.setDob(
                        rs.getDate("dob")
                                .toLocalDate()
                );

                account.setGender(
                        rs.getString("gender")
                );

                account.setPhone(
                        rs.getString("phone")
                );

                account.setAddress(
                        rs.getString("address")
                );

                account.setIdProof(
                        rs.getString("id_proof")
                );

                account.setBalance(
                        rs.getDouble("balance")
                );

                list.add(account);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // TOTAL ACCOUNTS
    // =========================

    public int getTotalAccounts() {

        int count = 0;

        String sql =
                "SELECT COUNT(*) FROM accounts";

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

    // =========================
    // UPDATE ACCOUNT
    // =========================

    public boolean updateAccount(Account account) {

        String sql =
                "UPDATE accounts SET " +
                "name=?," +
                "gender=?," +
                "phone=?," +
                "address=?," +
                "id_proof=?," +
                "balance=? " +
                "WHERE account_id=?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    account.getName()
            );

            ps.setString(
                    2,
                    account.getGender()
            );

            ps.setString(
                    3,
                    account.getPhone()
            );

            ps.setString(
                    4,
                    account.getAddress()
            );

            ps.setString(
                    5,
                    account.getIdProof()
            );

            ps.setDouble(
                    6,
                    account.getBalance()
            );

            ps.setLong(
                    7,
                    account.getAccountId()
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // DELETE ACCOUNT
    // =========================

    public boolean deleteAccount(long accountId) {

        String sql =
                "DELETE FROM accounts " +
                "WHERE account_id=?";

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

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
// =========================
// GENERATE ACCOUNT NUMBER
// =========================

public long generateAccountNumber() {

    long accountNumber = 1001;

    String sql =
            "SELECT MAX(account_id) FROM accounts";

    try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery()
    ) {

        if (rs.next()) {

            accountNumber =
                    rs.getLong(1) + 1;

            if (accountNumber == 1) {

                accountNumber = 1001;
            }
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return accountNumber;
}

}