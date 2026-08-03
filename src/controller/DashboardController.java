package controller;

import dao.DashboardDAO;

public class DashboardController {

    private DashboardDAO dao = new DashboardDAO();

    public int getTotalAccounts() {
        return dao.getTotalAccounts();
    }

    public int getTodayAccounts() {
        return dao.getTodayAccounts();
    }

    public int getTodayTransactions() {
        return dao.getTodayTransactions();
    }

    public double getTotalBankBalance() {
        return dao.getTotalBankBalance();
    }

    public double getTodayDeposits() {
        return dao.getTodayDeposits();
    }

    public double getTodayDebits() {
        return dao.getTodayDebits();
    }

    public int getAccountsByMonth(int month) {
        return dao.getAccountsCreatedByMonth(month);
    }

    public int getTransactionsByMonth(int month) {
        return dao.getTransactionsByMonth(month);
    }

    public String getSystemStatus() {
        return dao.getSystemStatus();
    }
}