package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Sidebar extends VBox {

    public Sidebar(Stage stage) {

        // =========================
        // SIDEBAR STYLE
        // =========================

        setPrefWidth(230);

        setSpacing(15);

        setPadding(new Insets(25));

        setStyle(
                "-fx-background-color:linear-gradient(to bottom,#111827,#0f172a);"
        );

        // =========================
        // LOGO SECTION
        // =========================

        Label logo =
                new Label("ByteBank");

        logo.setTextFill(Color.WHITE);

        logo.setStyle(
                "-fx-font-size:26px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label("Admin Panel");

        subtitle.setTextFill(Color.LIGHTGRAY);

        subtitle.setStyle(
                "-fx-font-size:13px;"
        );

        VBox logoBox = new VBox(5);

        logoBox.setAlignment(Pos.CENTER_LEFT);

        logoBox.getChildren().addAll(
                logo,
                subtitle
        );

        // =========================
        // MENU TITLE
        // =========================

        Label menu =
                new Label("MENU");

        menu.setTextFill(Color.web("#94a3b8"));

        menu.setStyle(
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // BUTTONS
        // =========================

        Button dashboardBtn =
                createButton("🏠 Dashboard");

        Button customersBtn =
                createButton("👥 Customers");

        Button createBtn =
                createButton("➕ Create Account");

        Button searchBtn =
                createButton("🔍 Search Account");

        Button updateBtn =
                createButton("✏ Update Account");

        Button deleteBtn =
                createButton("🗑 Delete Account");

        Button transactionBtn =
                createButton("💳 Transactions");
        
        Button transferBtn =
        createButton("💸 Fund Transfer");

        Button historyBtn =
                createButton("📜 Transaction History");

        Button logoutBtn =
                createButton("🚪 Logout");

        // =========================
        // BUTTON ACTIONS
        // =========================

        dashboardBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        // CUSTOMERS

        customersBtn.setOnAction(e -> {

            CustomersUI customersUI =
                    new CustomersUI(stage);

            stage.getScene().setRoot(
                    customersUI.getView()
            );
        });

        // CREATE ACCOUNT

        createBtn.setOnAction(e -> {

            CreateAccountUI createUI =
                    new CreateAccountUI(stage);

            stage.getScene().setRoot(
                    createUI.getView()
            );
        });

        // SEARCH ACCOUNT

        searchBtn.setOnAction(e -> {

            SearchUI searchUI =
                    new SearchUI(stage);

            stage.getScene().setRoot(
                    searchUI.getView()
            );
        });

        // UPDATE ACCOUNT

        updateBtn.setOnAction(e -> {

            UpdateAccountUI updateUI =
                    new UpdateAccountUI(stage);

            stage.getScene().setRoot(
                    updateUI.getView()
            );
        });

        // DELETE ACCOUNT

        deleteBtn.setOnAction(e -> {

            DeleteAccountUI deleteUI =
                    new DeleteAccountUI(stage);

            stage.getScene().setRoot(
                    deleteUI.getView()
            );
        });

        // TRANSACTIONS

        transactionBtn.setOnAction(e -> {

            TransactionUI transactionUI =
                    new TransactionUI(stage);

            stage.getScene().setRoot(
                    transactionUI.getView()
            );
        });

        // TRANSFER FUNDS

        transferBtn.setOnAction(e -> {

    FundTransferUI transferUI =
            new FundTransferUI(stage);

    stage.getScene().setRoot(
            transferUI.getView()
    );
});


        // HISTORY

        historyBtn.setOnAction(e -> {

            TransactionHistoryUI historyUI =
                    new TransactionHistoryUI(stage);

            stage.getScene().setRoot(
                    historyUI.getView()
            );
        });

        // LOGOUT

        logoutBtn.setOnAction(e -> {

            LoginUI loginUI =
                    new LoginUI(stage);

            stage.getScene().setRoot(
                    loginUI.getView()
            );
        });

        // =========================
        // SPACER
        // =========================

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        // =========================
        // FOOTER
        // =========================

        Label version =
                new Label("Version 1.0");

        version.setTextFill(Color.GRAY);

        version.setStyle(
                "-fx-font-size:11px;"
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        getChildren().addAll(
                logoBox,
                menu,
                dashboardBtn,
                customersBtn,
                createBtn,
                searchBtn,
                updateBtn,
                deleteBtn,
                transactionBtn,
                transferBtn,
                historyBtn,
                spacer,
                logoutBtn,
                version
        );
    }

    // =========================
    // BUTTON DESIGN
    // =========================

    private Button createButton(String text) {

        Button button =
                new Button(text);

        button.setAlignment(
                Pos.CENTER_LEFT
        );

        button.setPrefWidth(190);

        button.setPrefHeight(48);

        button.setStyle(
                "-fx-background-color:#1e293b;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;" +
                "-fx-padding:0 0 0 18;"
        );

        // Hover Effect

        button.setOnMouseEntered(e -> {

            button.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;" +
                    "-fx-padding:0 0 0 18;"
            );
        });

        button.setOnMouseExited(e -> {

            button.setStyle(
                    "-fx-background-color:#1e293b;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;" +
                    "-fx-padding:0 0 0 18;"
            );
        });

        return button;
    }
}