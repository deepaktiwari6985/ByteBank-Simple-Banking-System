package ui;

import dao.AccountDAO;
import dao.TransactionDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Account;
import model.Transaction;

public class CustomerDashboardUI {

    private BorderPane root =
            new BorderPane();

    public CustomerDashboardUI(Stage stage,
                               long accountId) {

        // =========================
        // SIDEBAR
        // =========================

        CustomerSidebar sidebar =
                new CustomerSidebar(
                        stage,
                        accountId
                );

        root.setLeft(sidebar);

        // =========================
        // MAIN CONTENT
        // =========================

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(30)
        );

        content.setStyle(
                "-fx-background-color:#0b1120;"
        );

        // =========================
        // HEADER
        // =========================

        HBox header =
                new HBox(15);

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        // =========================
        // ACCOUNT DETAILS
        // =========================

        AccountDAO accountDAO =
                new AccountDAO();

        Account account =
                accountDAO.getAccountById(
                        accountId
                );

        // =========================
        // TITLE
        // =========================

        Label title =
                new Label(
                        "Welcome " +
                                account.getName()
                );

        title.setTextFill(Color.WHITE);

        title.setStyle(
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // BALANCE
        // =========================

        Label balance =
                new Label(
                        "Current Balance: ₹" +
                                account.getBalance()
                );

        balance.setTextFill(
                Color.LIGHTGREEN
        );

        balance.setStyle(
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // TRANSACTION TABLE
        // =========================

        TableView<Transaction> table =
                new TableView<>();

        table.setPrefHeight(500);

        TableColumn<Transaction, Integer> idCol =
                new TableColumn<>("ID");

        idCol.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Transaction, String> typeCol =
                new TableColumn<>("Type");

        typeCol.setCellValueFactory(
                new PropertyValueFactory<>("type")
        );

        TableColumn<Transaction, Double> amountCol =
                new TableColumn<>("Amount");

        amountCol.setCellValueFactory(
                new PropertyValueFactory<>("amount")
        );

        TableColumn<Transaction, Object> dateCol =
                new TableColumn<>("Date");

        dateCol.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        table.getColumns().add(idCol);
table.getColumns().add(typeCol);
table.getColumns().add(amountCol);
table.getColumns().add(dateCol);;

        // =========================
        // LOAD TRANSACTIONS
        // =========================

        TransactionDAO dao =
                new TransactionDAO();

        ObservableList<Transaction> list =
                FXCollections.observableArrayList(
                        dao.getTransactions(
                                accountId
                        )
                );

        table.setItems(list);

        // =========================
        // ADD CONTENT
        // =========================

        content.getChildren().addAll(
                header,
                title,
                balance,
                table
        );

        root.setCenter(content);
    }

    public Parent getView() {
        return root;
    }
}