package model;

import java.time.LocalDate;

public class Account {

    private long accountId;
    private String name;
    private LocalDate dob;
    private String gender;
    private String phone;
    private String address;
    private String idProof;
    private String photoPath;
    private double balance;

    // Default Constructor
    public Account() {

    }

    // Parameterized Constructor
    public Account(long accountId,
                   String name,
                   LocalDate dob,
                   String gender,
                   String phone,
                   String address,
                   String idProof,
                   String photoPath,
                   double balance) {

        this.accountId = accountId;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.idProof = idProof;
        this.photoPath = photoPath;
        this.balance = balance;
    }

    public long getAccountId() {
        return accountId;
    }

    public void setAccountId(long accountId) {
        this.accountId = accountId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getIdProof() {
        return idProof;
    }

    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}