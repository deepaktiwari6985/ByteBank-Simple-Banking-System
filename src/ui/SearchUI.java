package ui;

import dao.AccountDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Account;

public class SearchUI {

    private BorderPane root = new BorderPane();

    public SearchUI(Stage stage) {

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

        // Back Action

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label("Search Account");

        title.setTextFill(Color.BLACK);

        title.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                backBtn,
                title
        );

        // =========================
        // SEARCH CARD
        // =========================

        VBox searchCard =
                new VBox(20);

        searchCard.setPadding(
                new Insets(30)
        );

        searchCard.setMaxWidth(700);

        searchCard.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        Label searchTitle =
                new Label(
                        "Find Customer Account"
                );

        searchTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // SEARCH FIELD
        // =========================

        TextField searchField =
                new TextField();

        searchField.setPromptText(
                "Enter Account Number"
        );

        searchField.setPrefHeight(45);

        searchField.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:14px;"
        );

        // =========================
        // SEARCH BUTTON
        // =========================

        Button searchBtn =
                new Button(
                        "Search Account"
                );

        searchBtn.setPrefWidth(220);

        searchBtn.setPrefHeight(45);

        searchBtn.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        searchBtn.setOnMouseEntered(e -> {

            searchBtn.setStyle(
                    "-fx-background-color:#2563eb;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        searchBtn.setOnMouseExited(e -> {

            searchBtn.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        // =========================
        // RESULT CARD
        // =========================

        VBox resultCard =
                new VBox(15);

        resultCard.setPadding(
                new Insets(25)
        );

        resultCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;"
        );

        // HIDE INITIALLY

        resultCard.setVisible(false);

        resultCard.setManaged(false);

        // =========================
        // SEARCH ACTION
        // =========================

        searchBtn.setOnAction(e -> {

            try {

                long accountId =
                        Long.parseLong(
                                searchField.getText()
                        );

                AccountDAO dao =
                        new AccountDAO();

                Account account =
                        dao.getAccountById(accountId);

                // SHOW RESULT CARD

                resultCard.setVisible(true);

                resultCard.setManaged(true);

                resultCard.getChildren().clear();

                if (account != null) {

                    Label found =
                            new Label(
                                    "Account Found"
                            );

                    found.setTextFill(
                            Color.web("#22c55e")
                    );

                    found.setStyle(
                            "-fx-font-size:20px;" +
                            "-fx-font-weight:bold;"
                    );

                    Label name =
                            createValue(
                                    "Name: " +
                                    account.getName()
                            );

                    Label phone =
                            createValue(
                                    "Phone: " +
                                    account.getPhone()
                            );

                    Label balance =
                            createValue(
                                    "Balance: ₹" +
                                    account.getBalance()
                            );

                    Button detailsBtn =
                            new Button(
                                    "View Details"
                            );

                    detailsBtn.setPrefWidth(180);

                    detailsBtn.setPrefHeight(40);

                    detailsBtn.setStyle(
                            "-fx-background-color:#22c55e;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:14px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:10;" +
                            "-fx-cursor:hand;"
                    );

                    // Hover

                    detailsBtn.setOnMouseEntered(ev -> {

                        detailsBtn.setStyle(
                                "-fx-background-color:#16a34a;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:14px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:10;" +
                                "-fx-cursor:hand;"
                        );
                    });

                    detailsBtn.setOnMouseExited(ev -> {

                        detailsBtn.setStyle(
                                "-fx-background-color:#22c55e;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:14px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:10;" +
                                "-fx-cursor:hand;"
                        );
                    });

                    detailsBtn.setOnAction(ev -> {

                        AccountDetailsUI details =
                                new AccountDetailsUI(
                                        stage,
                                        account.getAccountId()
                                );

                        stage.getScene().setRoot(
                                details.getView()
                        );
                    });

                    resultCard.getChildren().addAll(
                            found,
                            name,
                            phone,
                            balance,
                            detailsBtn
                    );

                } else {

                    Label notFound =
                            new Label(
                                    "Account Not Found"
                            );

                    notFound.setTextFill(
                            Color.web("#ef4444")
                    );

                    notFound.setStyle(
                            "-fx-font-size:18px;" +
                            "-fx-font-weight:bold;"
                    );

                    resultCard.getChildren().add(
                            notFound
                    );
                }

            } catch (Exception ex) {

                resultCard.setVisible(true);

                resultCard.setManaged(true);

                resultCard.getChildren().clear();

                Label error =
                        new Label(
                                "Invalid Account Number"
                        );

                error.setTextFill(
                        Color.web("#ef4444")
                );

                error.setStyle(
                        "-fx-font-size:16px;" +
                        "-fx-font-weight:bold;"
                );

                resultCard.getChildren().add(
                        error
                );
            }
        });

        // =========================
        // ENTER KEY SUPPORT
        // =========================

        searchField.setOnAction(e ->
                searchBtn.fire()
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        searchCard.getChildren().addAll(
                searchTitle,
                searchField,
                searchBtn,
                resultCard
        );

        content.getChildren().addAll(
                header,
                searchCard
        );

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);

        // AUTO FOCUS

        searchField.requestFocus();
    }

    // =========================
    // VALUE STYLE
    // =========================

    private Label createValue(
            String text
    ) {

        Label label =
                new Label(text);

        label.setTextFill(
                Color.BLACK
        );

        label.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    public Parent getView() {
        return root;
    }
}