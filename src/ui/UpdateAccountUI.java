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
import util.AlertUtil;

public class UpdateAccountUI {

    private BorderPane root = new BorderPane();

    public UpdateAccountUI(Stage stage) {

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

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label("Update Account");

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
                new Label("Edit Customer Information");

        formTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // FIELDS
        // =========================

        TextField accField =
                createField(
                        "Enter Account Number"
                );

        TextField name =
                createField(
                        "Enter Customer Name"
                );

        TextField phone =
                createField(
                        "Enter Phone Number"
                );

        TextArea address =
                new TextArea();

        address.setPromptText(
                "Enter Address"
        );

        address.setPrefWidth(320);

        address.setPrefHeight(90);

        address.setStyle(
                "-fx-control-inner-background:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:14px;"
        );

        // =========================
        // BUTTONS
        // =========================

        Button loadBtn =
                createButton(
                        "Load Account"
                );

        Button updateBtn =
                createButton(
                        "Update Account"
                );

        // =========================
        // DAO
        // =========================

        AccountDAO dao =
                new AccountDAO();

        // =========================
        // LOAD ACCOUNT
        // =========================

        loadBtn.setOnAction(e -> {

            try {

                Account acc =
                        dao.getAccountById(
                                Long.parseLong(
                                        accField.getText()
                                )
                        );

                if (acc != null) {

                    name.setText(
                            acc.getName()
                    );

                    phone.setText(
                            acc.getPhone()
                    );

                    address.setText(
                            acc.getAddress()
                    );

                    AlertUtil.showInfo(
                            "Account Loaded Successfully"
                    );

                } else {

                    AlertUtil.showError(
                            "Account Not Found"
                    );
                }

            } catch (Exception ex) {

                AlertUtil.showError(
                        "Invalid Account Number"
                );
            }
        });

        // =========================
        // UPDATE ACCOUNT
        // =========================

        updateBtn.setOnAction(e -> {

            try {

                Account acc =
                        dao.getAccountById(
                                Long.parseLong(
                                        accField.getText()
                                )
                        );

                if (acc == null) {

                    AlertUtil.showError(
                            "Account Not Found"
                    );

                    return;
                }

                acc.setName(
                        name.getText()
                );

                acc.setPhone(
                        phone.getText()
                );

                acc.setAddress(
                        address.getText()
                );

                if (dao.updateAccount(acc)) {

                    AlertUtil.showInfo(
                            "Account Updated Successfully"
                    );

                } else {

                    AlertUtil.showError(
                            "Update Failed"
                    );
                }

            } catch (Exception ex) {

                AlertUtil.showError(
                        "Invalid Input"
                );
            }
        });

        // =========================
        // BUTTON BOX
        // =========================

        VBox buttonBox =
                new VBox(15);

        buttonBox.setAlignment(
                Pos.CENTER
        );

        buttonBox.getChildren().addAll(
                loadBtn,
                updateBtn
        );

        // =========================
        // ADD COMPONENTS
        // =========================

        formCard.getChildren().addAll(
                formTitle,
                accField,
                name,
                phone,
                address,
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

    // =========================
    // BUTTON STYLE
    // =========================

    private Button createButton(
            String text
    ) {

        Button btn =
                new Button(text);

        btn.setPrefWidth(260);

        btn.setPrefHeight(42);

        btn.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        btn.setOnMouseEntered(e -> {

            btn.setStyle(
                    "-fx-background-color:#2563eb;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        btn.setOnMouseExited(e -> {

            btn.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:14px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;"
            );
        });

        return btn;
    }

    public Parent getView() {
        return root;
    }
}