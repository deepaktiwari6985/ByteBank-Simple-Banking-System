package ui;

import dao.AccountDAO;
import dao.TransactionDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import model.Account;
import model.Transaction;

import java.time.LocalDateTime;

public class DashboardUI {

    private BorderPane root = new BorderPane();

    public DashboardUI(Stage stage) {

        // =========================
        // ROOT FIX
        // =========================

        root.setMaxSize(
                Double.MAX_VALUE,
                Double.MAX_VALUE
        );

        // =========================
        // ROOT BACKGROUND
        // =========================

        root.setStyle(
                "-fx-background-color:#f3f4f6;"
        );

        // =========================
        // SIDEBAR
        // =========================

        Sidebar sidebar =
                new Sidebar(stage);

        root.setLeft(sidebar);

        // =========================
        // MAIN CONTENT
        // =========================

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(20)
        );

        content.setMaxSize(
                Double.MAX_VALUE,
                Double.MAX_VALUE
        );

        // =========================
        // HEADER
        // =========================

        HBox header =
                new HBox(20);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label dashboardTitle =
                new Label("Dashboard");

        dashboardTitle.setTextFill(
                Color.BLACK
        );

        dashboardTitle.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label admin =
                new Label("Admin");

        admin.setTextFill(
                Color.BLACK
        );

        admin.setStyle(
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                dashboardTitle,
                spacer,
                admin
        );

        // =========================
        // DATABASE COUNTS
        // =========================

        AccountDAO accountDAO =
                new AccountDAO();

        TransactionDAO transactionDAO =
                new TransactionDAO();

        int totalAccounts =
                accountDAO.getTotalAccounts();

        int totalTransactions =
                transactionDAO.getTotalTransactions();

        // =========================
        // STATS CARDS
        // =========================

        HBox cards =
                new HBox(20);

        cards.setMaxWidth(
                Double.MAX_VALUE
        );

        VBox card1 =
                createCard(
                        "Total Accounts",
                        String.valueOf(totalAccounts),
                        "All Registered Accounts",
                        "#2563eb",
                        "#1d4ed8"
                );

        VBox card2 =
                createCard(
                        "New Accounts",
                        String.valueOf(totalAccounts),
                        "Live Database Records",
                        "#22c55e",
                        "#16a34a"
                );

        VBox card3 =
                createCard(
                        "Transactions",
                        String.valueOf(totalTransactions),
                        "Completed Transactions",
                        "#f59e0b",
                        "#ea580c"
                );

        VBox card4 =
                createCard(
                        "System Status",
                        "ACTIVE",
                        "All Systems Operational",
                        "#a855f7",
                        "#9333ea"
                );

        cards.getChildren().addAll(
                card1,
                card2,
                card3,
                card4
        );

        // =========================
        // ACCOUNTS TABLE CARD
        // =========================

        VBox accountsCard =
                new VBox(15);

        accountsCard.setPadding(
                new Insets(20)
        );

        accountsCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;"
        );

        Label accountsTitle =
                new Label("All Accounts");

        accountsTitle.setTextFill(
                Color.BLACK
        );

        accountsTitle.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // ACCOUNTS TABLE
        // =========================

        TableView<Account> accountsTable =
                new TableView<>();

        accountsTable.setPrefHeight(350);

        accountsTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        accountsTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-control-inner-background:white;" +
                "-fx-table-cell-border-color:#d1d5db;" +
                "-fx-font-size:14px;"
        );

        // HEADER STYLE

        accountsTable.widthProperty().addListener(
                (obs, oldVal, newVal) -> {

                    accountsTable.lookupAll(
                            ".column-header-background"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    accountsTable.lookupAll(
                            ".column-header"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    accountsTable.lookupAll(
                            ".column-header .label"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-text-fill:#1f2937;" +
                                    "-fx-font-size:14px;" +
                                    "-fx-font-weight:bold;"
                            )
                    );
                }
        );

        TableColumn<Account, Long> accIdCol =
                new TableColumn<>("Account No");

        accIdCol.setCellValueFactory(
                new PropertyValueFactory<>("accountId")
        );

        TableColumn<Account, String> accNameCol =
                new TableColumn<>("Name");

        accNameCol.setCellValueFactory(
                new PropertyValueFactory<>("name")
        );

        TableColumn<Account, String> accPhoneCol =
                new TableColumn<>("Phone");

        accPhoneCol.setCellValueFactory(
                new PropertyValueFactory<>("phone")
        );

        TableColumn<Account, Double> accBalanceCol =
                new TableColumn<>("Balance");

        accBalanceCol.setCellValueFactory(
                new PropertyValueFactory<>("balance")
        );

        accountsTable.getColumns().add(accIdCol);
        accountsTable.getColumns().add(accNameCol);
        accountsTable.getColumns().add(accPhoneCol);
        accountsTable.getColumns().add(accBalanceCol);

        ObservableList<Account> accountList =
                FXCollections.observableArrayList(
                        accountDAO.getAllAccounts()
                );

        accountsTable.setItems(accountList);

        // CLICKABLE ROWS

        accountsTable.setRowFactory(tv -> {

            TableRow<Account> row =
                    new TableRow<>();

            row.setOnMouseClicked(event -> {

                if (!row.isEmpty()) {

                    Account account =
                            row.getItem();

                    AccountDetailsUI details =
                            new AccountDetailsUI(
                                    stage,
                                    account.getAccountId()
                            );

                    stage.getScene().setRoot(
                            details.getView()
                    );
                }
            });

            return row;
        });

        accountsCard.getChildren().addAll(
                accountsTitle,
                accountsTable
        );

        // =========================
        // TRANSACTION CARD
        // =========================

        VBox tableCard =
                new VBox(15);

        tableCard.setPadding(
                new Insets(20)
        );

        tableCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;"
        );

        Label tableTitle =
                new Label("Recent Transactions");

        tableTitle.setTextFill(
                Color.BLACK
        );

        tableTitle.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // TRANSACTION TABLE
        // =========================

        TableView<Transaction> table =
                new TableView<>();

        table.setPrefHeight(320);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-control-inner-background:white;" +
                "-fx-table-cell-border-color:#d1d5db;" +
                "-fx-font-size:14px;"
        );

        // HEADER STYLE

        table.widthProperty().addListener(
                (obs, oldVal, newVal) -> {

                    table.lookupAll(
                            ".column-header-background"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    table.lookupAll(
                            ".column-header"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    table.lookupAll(
                            ".column-header .label"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-text-fill:#1f2937;" +
                                    "-fx-font-size:14px;" +
                                    "-fx-font-weight:bold;"
                            )
                    );
                }
        );

        TableColumn<Transaction, Integer> idCol =
                new TableColumn<>("Transaction ID");

        idCol.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Transaction, Long> accCol =
                new TableColumn<>("Account");

        accCol.setCellValueFactory(
                new PropertyValueFactory<>("accountId")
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

        TableColumn<Transaction, LocalDateTime> dateCol =
                new TableColumn<>("Date");

        dateCol.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        table.getColumns().add(idCol);
        table.getColumns().add(accCol);
        table.getColumns().add(typeCol);
        table.getColumns().add(amountCol);
        table.getColumns().add(dateCol);

        // MYSQL TRANSACTIONS

        ObservableList<Transaction> list =
                FXCollections.observableArrayList();

        try {

            list.addAll(
                    transactionDAO.getAllTransactions()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        table.setItems(list);

        tableCard.getChildren().addAll(
                tableTitle,
                table
        );

        // =========================
        // ADD EVERYTHING
        // =========================

        content.getChildren().addAll(
                header,
                cards,
                accountsCard,
                tableCard
        );

        // =========================
        // SCROLL FIX
        // =========================

        ScrollPane scroll =
                new ScrollPane();

        scroll.setContent(content);

        content.prefWidthProperty().bind(
                scroll.widthProperty().subtract(20)
        );

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);
    }

    // =========================
    // CARD METHOD
    // =========================

    private VBox createCard(
            String title,
            String value,
            String subtitle,
            String c1,
            String c2
    ) {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
        );

        box.setPrefWidth(300);

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        box.setStyle(
                "-fx-background-color:linear-gradient(to right,"
                        + c1 + "," + c2 + ");" +
                        "-fx-background-radius:15;"
        );

        Label t =
                new Label(title);

        t.setTextFill(
                Color.WHITE
        );

        Label v =
                new Label(value);

        v.setTextFill(
                Color.WHITE
        );

        v.setStyle(
                "-fx-font-size:32px;" +
                "-fx-font-weight:bold;"
        );

        Label sub =
                new Label(subtitle);

        sub.setTextFill(
                Color.WHITE
        );

        box.getChildren().addAll(
                t,
                v,
                sub
        );

        return box;
    }

    public Parent getView() {
        return root;
    }
}