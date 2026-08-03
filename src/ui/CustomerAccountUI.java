package ui;

import dao.AccountDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Account;

public class CustomerAccountUI {

    private BorderPane root =
            new BorderPane();

    public CustomerAccountUI(Stage stage,
                             long accountId) {

        // =========================
        // ROOT BACKGROUND
        // =========================

        root.setStyle(
                "-fx-background-color:#f3f4f6;"
        );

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
                new VBox(25);

        content.setPadding(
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

        // Hover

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

            CustomerDashboardUI dashboard =
                    new CustomerDashboardUI(
                            stage,
                            accountId
                    );

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label pageTitle =
                new Label("My Account");

        pageTitle.setTextFill(Color.BLACK);

        pageTitle.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                backBtn,
                pageTitle
        );

        // =========================
        // LOAD ACCOUNT
        // =========================

        AccountDAO dao =
                new AccountDAO();

        Account account =
                dao.getAccountById(
                        accountId
                );

        // =========================
        // NULL SAFETY
        // =========================

        if (account == null) {

            Label error =
                    new Label(
                            "Account Not Found"
                    );

            error.setStyle(
                    "-fx-text-fill:red;" +
                    "-fx-font-size:22px;" +
                    "-fx-font-weight:bold;"
            );

            VBox errorBox =
                    new VBox(error);

            errorBox.setAlignment(
                    Pos.CENTER
            );

            root.setCenter(errorBox);

            return;
        }

        // =========================
        // ACCOUNT CARD
        // =========================

        VBox card =
                new VBox(18);

        card.setPadding(
                new Insets(30)
        );

        card.setMaxWidth(700);

        card.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        Label title =
                new Label(
                        "Customer Information"
                );

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // DETAILS
        // =========================

        Label accNo =
                createLabel(
                        "Account Number: "
                                + account.getAccountId()
                );

        Label name =
                createLabel(
                        "Name: "
                                + account.getName()
                );

        Label balance =
                createLabel(
                        "Balance: ₹"
                                + account.getBalance()
                );

        Label gender =
                createLabel(
                        "Gender: "
                                + account.getGender()
                );

        Label phone =
                createLabel(
                        "Phone: "
                                + account.getPhone()
                );

        Label address =
                createLabel(
                        "Address: "
                                + account.getAddress()
                );

        Label dob =
                createLabel(
                        "DOB: "
                                + account.getDob()
                );

        card.getChildren().addAll(
                title,
                accNo,
                name,
                balance,
                gender,
                phone,
                address,
                dob
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        content.getChildren().addAll(
                header,
                card
        );

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);
    }

    // =========================
    // LABEL STYLE
    // =========================

    private Label createLabel(
            String text
    ) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:700;"
        );

        return label;
    }

    public Parent getView() {
        return root;
    }
}