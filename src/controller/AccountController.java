package controller;

import dao.AccountDAO;
import model.Account;
import util.AlertUtil;
import util.ValidationUtil;

import java.util.Random;

public class AccountController {

    private AccountDAO dao = new AccountDAO();

    // Create Account
    public boolean createAccount(Account account) {

        try {

            if (account.getName().isEmpty()) {
                AlertUtil.showError("Name Required");
                return false;
            }

            if (!ValidationUtil.isPhoneValid(account.getPhone())) {
                AlertUtil.showError("Invalid Phone Number");
                return false;
            }

            if (account.getBalance() < 0) {
                AlertUtil.showError("Invalid Deposit Amount");
                return false;
            }

            account.setAccountId(generateAccountNumber());

            return dao.saveAccount(account);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Search Account
    public Account searchAccount(long accountId) {
        return dao.getAccountById(accountId);
    }

    // Generate Account Number
    private long generateAccountNumber() {
        return 100000 + new Random().nextInt(999999);
    }
}