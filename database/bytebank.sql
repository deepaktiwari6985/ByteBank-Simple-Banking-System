USE bytebank;

DROP TABLE IF EXISTS transactions;

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (

    account_id BIGINT PRIMARY KEY,

    name VARCHAR(100),

    dob DATE,

    gender VARCHAR(20),

    phone VARCHAR(20),

    address TEXT,

    id_proof VARCHAR(100),

    balance DOUBLE
);
CREATE TABLE transactions (

    id INT PRIMARY KEY AUTO_INCREMENT,

    account_id BIGINT,

    type VARCHAR(20),

    amount DOUBLE,

    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (account_id)
    REFERENCES accounts(account_id)
    ON DELETE CASCADE
);
CREATE TABLE customer_login (

    id INT PRIMARY KEY AUTO_INCREMENT,

    account_id BIGINT UNIQUE,

    username VARCHAR(100) UNIQUE,

    password VARCHAR(255),

    FOREIGN KEY (account_id)
    REFERENCES accounts(account_id)
    ON DELETE CASCADE
);
INSERT INTO accounts VALUES
(1001,'Rahul Sharma','2001-05-12','Male','9876543210','Delhi','PAN',25000),

(1002,'Priya Verma','2000-08-22','Female','9123456780','Mumbai','Aadhar',18000),

(1003,'Aman Patel','1999-11-10','Male','9988776655','Ahmedabad','Driving License',35000),

(1004,'Sneha Singh','2002-02-18','Female','9011223344','Lucknow','PAN',12000),

(1005,'Rohit Kumar','2001-07-30','Male','9090909090','Patna','Aadhar',40000);

INSERT INTO transactions(account_id,type,amount) VALUES
(1001,'Deposit',5000),
(1001,'Debit',2000),

(1002,'Deposit',7000),
(1002,'Debit',1500),

(1003,'Deposit',12000),
(1003,'Debit',3000),

(1004,'Deposit',2500),
(1004,'Debit',500),

(1005,'Deposit',10000),
(1005,'Debit',4000);
select * from transactions
select * from customer_login

