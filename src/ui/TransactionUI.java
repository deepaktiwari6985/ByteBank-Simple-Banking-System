package ui;

import controller.TransactionController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import util.AlertUtil;

public class TransactionUI {

    private BorderPane root = new BorderPane();

    public TransactionUI(Stage stage) {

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

        VBox content = new VBox(25);

        content.setPadding(new Insets(25));

        // =========================
        // HEADER
        // =========================

        HBox header = new HBox(15);

        header.setAlignment(Pos.CENTER_LEFT);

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
                new Label("Transaction Module");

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
                        "Process Banking Transaction"
                );

        formTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;" +
                "-fx-opacity:1;"
        );

        // =========================
        // ACCOUNT FIELD
        // =========================

        TextField accountField =
                createField(
                        "Enter Account Number"
                );

        // =========================
        // AMOUNT FIELD
        // =========================

        TextField amountField =
                createField(
                        "Enter Amount"
                );

        // =========================
        // TRANSACTION TYPE
        // =========================

        ComboBox<String> type =
                new ComboBox<>();

        type.getItems().addAll(
                "Deposit",
                "Debit"
        );

        type.setPromptText(
                "Select Transaction Type"
        );

        type.setPrefHeight(45);

        type.setStyle(
                "-fx-background-color:white;" +
                "-fx-font-size:14px;" +
                "-fx-background-radius:10;"
        );

        // DROPDOWN STYLE

        type.setCellFactory(lv -> {

            ListCell<String> cell =
                    new ListCell<>() {

                        @Override
                        protected void updateItem(
                                String item,
                                boolean empty
                        ) {

                            super.updateItem(
                                    item,
                                    empty
                            );

                            if (empty || item == null) {

                                setText(null);

                            } else {

                                setText(item);

                                setTextFill(
                                        Color.BLACK
                                );

                                setStyle(
                                        "-fx-background-color:white;"
                                );
                            }
                        }
                    };

            return cell;
        });

        // BUTTON CELL

        type.setButtonCell(
                new ListCell<>() {

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty
                    ) {

                        super.updateItem(
                                item,
                                empty
                        );

                        if (empty || item == null) {

                            setText(
                                    "Select Transaction Type"
                            );

                            setTextFill(
                                    Color.GRAY
                            );

                        } else {

                            setText(item);

                            setTextFill(
                                    Color.BLACK
                            );
                        }
                    }
                }
        );

        // =========================
        // PROCESS BUTTON
        // =========================

        Button process =
                new Button(
                        "Process Transaction"
                );

        process.setPrefWidth(250);

        process.setPrefHeight(45);

        process.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        process.setOnMouseEntered(e -> {

            process.setStyle(
                    "-fx-background-color:#2563eb;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        process.setOnMouseExited(e -> {

            process.setStyle(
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

        process.setOnAction(e -> {

            try {

                if (
                        accountField.getText().isEmpty() ||
                        amountField.getText().isEmpty() ||
                        type.getValue() == null
                ) {

                    AlertUtil.showError(
                            "Please Fill All Fields"
                    );

                    return;
                }

                long accountId =
                        Long.parseLong(
                                accountField.getText()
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

                TransactionController controller =
                        new TransactionController();

                boolean success = false;

                if (
                        type.getValue().equals(
                                "Deposit"
                        )
                ) {

                    success =
                            controller.deposit(
                                    accountId,
                                    amount
                            );

                } else {

                    success =
                            controller.debit(
                                    accountId,
                                    amount
                            );
                }

                if (success) {

                    AlertUtil.showInfo(
                            "Transaction Successful"
                    );

                    accountField.clear();

                    amountField.clear();

                    type.setValue(null);

                    accountField.requestFocus();

                } else {

                    AlertUtil.showError(
                            "Transaction Failed"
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
                new VBox(process);

        buttonBox.setAlignment(
                Pos.CENTER
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        formCard.getChildren().addAll(
                formTitle,
                accountField,
                amountField,
                type,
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

        accountField.requestFocus();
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