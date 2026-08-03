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

public class AccountDetailsUI {

    private BorderPane root = new BorderPane();

    public AccountDetailsUI(Stage stage,
                            long accountId) {

        root.setStyle(
                "-fx-background-color:#0b1120;"
        );

        // =========================
        // SIDEBAR
        // =========================

        Sidebar sidebar =
                new Sidebar(stage);

        root.setLeft(sidebar);

        // =========================
        // DAO
        // =========================

        AccountDAO dao =
                new AccountDAO();

        TransactionDAO transactionDAO =
                new TransactionDAO();

        Account account =
                dao.getAccountById(accountId);

        // =========================
        // MAIN CONTAINER
        // =========================

        VBox container =
                new VBox(25);

        container.setPadding(
                new Insets(25)
        );

        // =========================
        // HEADER
        // =========================

        HBox header =
                new HBox(15);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Button backBtn =
                new Button("← Back");

        backBtn.setPrefWidth(120);

        backBtn.setPrefHeight(40);

        backBtn.setStyle(
                "-fx-background-color:#334155;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        backBtn.setOnMouseEntered(e -> {

            backBtn.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        backBtn.setOnMouseExited(e -> {

            backBtn.setStyle(
                    "-fx-background-color:#334155;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        // BACK ACTION

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label(
                        "Account Details"
                );

        title.setTextFill(Color.WHITE);

        title.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                backBtn,
                title
        );

        // =========================
        // CARD
        // =========================

        VBox card =
                new VBox(25);

        card.setPadding(
                new Insets(30)
        );

        card.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        // =========================
        // FIELDS
        // =========================

        GridPane grid =
                new GridPane();

        grid.setHgap(20);

        grid.setVgap(18);

        Label name =
                createValue(
                        account.getName()
                );

        Label phone =
                createValue(
                        account.getPhone()
                );

        Label gender =
                createValue(
                        account.getGender()
                );

        Label address =
                createValue(
                        account.getAddress()
                );

        Label idProof =
                createValue(
                        account.getIdProof()
                );

        Label balance =
                createValue(
                        "₹ " +
                        account.getBalance()
                );

        // =========================
        // LABELS + VALUES
        // =========================

        grid.add(
                createLabel("Account Number"),
                0,
                0
        );

        grid.add(
                createValue(
                        String.valueOf(
                                account.getAccountId()
                        )
                ),
                1,
                0
        );

        grid.add(
                createLabel("Full Name"),
                0,
                1
        );

        grid.add(name, 1, 1);

        grid.add(
                createLabel("Phone"),
                0,
                2
        );

        grid.add(phone, 1, 2);

        grid.add(
                createLabel("Gender"),
                0,
                3
        );

        grid.add(gender, 1, 3);

        grid.add(
                createLabel("Address"),
                0,
                4
        );

        grid.add(address, 1, 4);

        grid.add(
                createLabel("ID Proof"),
                0,
                5
        );

        grid.add(idProof, 1, 5);

        grid.add(
                createLabel("Balance"),
                0,
                6
        );

        grid.add(balance, 1, 6);

        // =========================
        // MINI STATEMENT TITLE
        // =========================

        Label statementTitle =
                new Label("Mini Statement");

        statementTitle.setTextFill(
        Color.web("#ffffff")
);

        statementTitle.setStyle(
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // TABLE
        // =========================

        TableView<Transaction> table =
                new TableView<>();

        table.setPrefHeight(250);

        table.setStyle(
        "-fx-background-color:white;" +
        "-fx-control-inner-background:white;" +
        "-fx-table-cell-border-color:#d1d5db;" +
        "-fx-font-size:15px;"
);
        table.widthProperty().addListener(
        (observable, oldValue, newValue) -> {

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

        TableColumn<Transaction, LocalDateTime> dateCol =
                new TableColumn<>("Date");

        dateCol.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        table.getColumns().add(idCol);
        table.getColumns().add(typeCol);
        table.getColumns().add(amountCol);
        table.getColumns().add(dateCol);

        // =========================
        // MYSQL TRANSACTIONS
        // =========================

        ObservableList<Transaction> list =
                FXCollections.observableArrayList(
                        transactionDAO.getTransactions(accountId)
                );

        table.setItems(list);

        // =========================
        // ADD COMPONENTS
        // =========================

        card.getChildren().addAll(
                grid,
                statementTitle,
                table
        );

        container.getChildren().addAll(
                header,
                card
        );

        ScrollPane scroll =
                new ScrollPane(container);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#0b1120;"
        );

        root.setCenter(scroll);
    }

    // =========================
    // LABEL STYLE
    // =========================

    private Label createLabel(String text) {

        Label label =
                new Label(text);

        label.setTextFill(
                Color.web("#94a3b8")
        );

        label.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    // =========================
    // VALUE STYLE
    // =========================

    private Label createValue(String text) {

        Label label =
                new Label(text);

        label.setTextFill(Color.WHITE);

        label.setStyle(
                "-fx-font-size:16px;"
        );

        return label;
    }

    public Parent getView() {
        return root;
    }
}