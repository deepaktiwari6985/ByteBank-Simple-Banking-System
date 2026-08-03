// ==========================
// FILE: CustomerSidebar.java
// ==========================

package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomerSidebar extends VBox {

    public CustomerSidebar(Stage stage,
                           long accountId) {

        setPrefWidth(250);

        setSpacing(15);

        setPadding(new Insets(25));

        setStyle(
                "-fx-background-color:#111827;"
        );

        // DASHBOARD

        Button dashboard =
                createButton("Dashboard");

        dashboard.setOnAction(e -> {

            CustomerDashboardUI ui =
                    new CustomerDashboardUI(
                            stage,
                            accountId
                    );

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        // MY ACCOUNT

        Button account =
                createButton("My Account");

        account.setOnAction(e -> {

            CustomerAccountUI ui =
                    new CustomerAccountUI(
                            stage,
                            accountId
                    );

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        // TRANSACTIONS

        Button transactions =
                createButton("Transactions");

        transactions.setOnAction(e -> {

            CustomerTransactionsUI ui =
                    new CustomerTransactionsUI(
                            stage,
                            accountId
                    );

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        //FUND TRANSFER

        Button transfer =
                createButton("Fund Transfer");

        transfer.setOnAction(e -> {

    CustomerTransferUI ui =
            new CustomerTransferUI(
                    stage,
                    accountId
            );

    stage.getScene().setRoot(
            ui.getView()
    );
});

        // LOGOUT

        Button logout =
                createButton("Logout");

        logout.setStyle(
                "-fx-background-color:#dc2626;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        logout.setOnAction(e -> {

            LoginUI ui =
                    new LoginUI(stage);

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        Region spacer =
                new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        getChildren().addAll(
                dashboard,
                account,
                transactions,
                transfer,
                spacer,
                logout
        );
    }

    private Button createButton(
            String text
    ) {

        Button btn =
                new Button(text);

        btn.setPrefWidth(200);

        btn.setPrefHeight(45);

        btn.setAlignment(Pos.CENTER_LEFT);

        btn.setStyle(
                "-fx-background-color:#1f2937;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        return btn;
    }
}