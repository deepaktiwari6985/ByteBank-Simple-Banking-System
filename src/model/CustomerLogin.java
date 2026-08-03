package model;

public class CustomerLogin {

    private int id;
    private long accountId;
    private String username;
    private String password;

    public CustomerLogin() {

    }

    public CustomerLogin(int id,
                         long accountId,
                         String username,
                         String password) {

        this.id = id;
        this.accountId = accountId;
        this.username = username;
        this.password = password;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
