package ui;

import dao.TransactionDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import util.AlertUtil;

public class FundTransferUI {

    private BorderPane root =
            new BorderPane();

    public FundTransferUI(Stage stage) {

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

        // BACK ACTION

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label("Fund Transfer");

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

        formCard.setMaxWidth(650);

        formCard.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        Label formTitle =
                new Label(
                        "Transfer Funds Between Accounts"
                );

        formTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // SENDER FIELD
        // =========================

        TextField senderField =
                createField(
                        "Enter Sender Account Number"
                );

        // =========================
        // RECEIVER FIELD
        // =========================

        TextField receiverField =
                createField(
                        "Enter Receiver Account Number"
                );

        // =========================
        // AMOUNT FIELD
        // =========================

        TextField amountField =
                createField(
                        "Enter Transfer Amount"
                );

        // =========================
        // BUTTON
        // =========================

        Button transferBtn =
                new Button(
                        "Transfer Funds"
                );

        transferBtn.setPrefWidth(250);

        transferBtn.setPrefHeight(45);

        transferBtn.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        );

        // HOVER EFFECT

        transferBtn.setOnMouseEntered(e -> {

            transferBtn.setStyle(
                    "-fx-background-color:#2563eb;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        transferBtn.setOnMouseExited(e -> {

            transferBtn.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        // =========================
        // BUTTON ACTION
        // =========================

        transferBtn.setOnAction(e -> {

            try {

                if (
                        senderField.getText().isEmpty() ||
                        receiverField.getText().isEmpty() ||
                        amountField.getText().isEmpty()
                ) {

                    AlertUtil.showError(
                            "Please Fill All Fields"
                    );

                    return;
                }

                long senderId =
                        Long.parseLong(
                                senderField.getText()
                        );

                long receiverId =
                        Long.parseLong(
                                receiverField.getText()
                        );

                double amount =
                        Double.parseDouble(
                                amountField.getText()
                        );

                if (amount <= 0) {

                    AlertUtil.showError(
                            "Amount Must Be Greater Than 0"
                    );

                    return;
                }

                TransactionDAO dao =
                        new TransactionDAO();

                boolean success =
                        dao.transferFunds(
                                senderId,
                                receiverId,
                                amount
                        );

                if (success) {

                    AlertUtil.showInfo(
                            "Fund Transfer Successful"
                    );

                    senderField.clear();

                    receiverField.clear();

                    amountField.clear();

                    senderField.requestFocus();

                } else {

                    AlertUtil.showError(
                            "Transfer Failed"
                    );
                }

            } catch (NumberFormatException ex) {

                AlertUtil.showError(
                        "Invalid Number Format"
                );

            } catch (Exception ex) {

                AlertUtil.showError(
                        "Something Went Wrong"
                );

                ex.printStackTrace();
            }
        });

        VBox buttonBox =
                new VBox(transferBtn);

        buttonBox.setAlignment(
                Pos.CENTER
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        formCard.getChildren().addAll(
                formTitle,
                senderField,
                receiverField,
                amountField,
                buttonBox
        );

        content.getChildren().addAll(
                header,
                formCard
        );

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);

        senderField.requestFocus();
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

        field.setPrefHeight(45);

        field.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:14px;"
        );

        return field;
    }

    public Parent getView() {

        return root;
    }
}