package ui;

import dao.AccountDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import util.AlertUtil;

public class DeleteAccountUI {

    private BorderPane root = new BorderPane();

    public DeleteAccountUI(Stage stage) {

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
                new Label("Delete Account");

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
        // FORM CARD
        // =========================

        VBox formCard =
                new VBox(20);

        formCard.setPadding(
                new Insets(30)
        );

        formCard.setMaxWidth(700);

        formCard.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        Label formTitle =
                new Label(
                        "Remove Customer Account"
                );

        formTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // ACCOUNT FIELD
        // =========================

        TextField accField =
                createField(
                        "Enter Account Number"
                );

        // =========================
        // DELETE BUTTON
        // =========================

        Button deleteBtn =
                new Button(
                        "Delete Account"
                );

        deleteBtn.setPrefWidth(260);

        deleteBtn.setPrefHeight(45);

        deleteBtn.setStyle(
                "-fx-background-color:#ef4444;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        deleteBtn.setOnMouseEntered(e -> {

            deleteBtn.setStyle(
                    "-fx-background-color:#dc2626;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        deleteBtn.setOnMouseExited(e -> {

            deleteBtn.setStyle(
                    "-fx-background-color:#ef4444;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        // =========================
        // DELETE ACTION
        // =========================

        deleteBtn.setOnAction(e -> {

            try {

                long accNo =
                        Long.parseLong(
                                accField.getText()
                        );

                AccountDAO dao =
                        new AccountDAO();

                boolean deleted =
                        dao.deleteAccount(accNo);

                if (deleted) {

                    AlertUtil.showInfo(
                            "Account Deleted Successfully"
                    );

                    accField.clear();

                } else {

                    AlertUtil.showError(
                            "Delete Failed"
                    );
                }

            } catch (Exception ex) {

                AlertUtil.showError(
                        "Invalid Account Number"
                );
            }
        });

        // =========================
        // BUTTON BOX
        // =========================

        VBox buttonBox =
                new VBox(deleteBtn);

        buttonBox.setAlignment(
                Pos.CENTER
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        formCard.getChildren().addAll(
                formTitle,
                accField,
                buttonBox
        );

        container.getChildren().addAll(
                header,
                formCard
        );

        ScrollPane scroll =
                new ScrollPane(container);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);

        // AUTO FOCUS

        accField.requestFocus();
    }

    // =========================
    // FIELD STYLE
    // =========================

    private TextField createField(
            String text
    ) {

        TextField field =
                new TextField();

        field.setPromptText(text);

        field.setPrefWidth(320);

        field.setPrefHeight(42);

        field.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-font-size:14px;" +
                "-fx-background-radius:10;"
        );

        return field;
    }

    public Parent getView() {
        return root;
    }
}