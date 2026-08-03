package model;

import java.time.LocalDateTime;

public class Transaction {

    private int id;
    private long accountId;
    private String type;
    private double amount;
    private LocalDateTime date;

    public Transaction() {

    }

    public Transaction(int id,
                       long accountId,
                       String type,
                       double amount,
                       LocalDateTime date) {

        this.id = id;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getAccountId() {
        return accountId;
    }

    public void setAccountId(long accountId) {
        this.accountId = accountId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}