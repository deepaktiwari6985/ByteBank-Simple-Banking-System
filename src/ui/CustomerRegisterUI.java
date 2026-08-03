package ui;

import dao.AccountDAO;
import dao.CustomerLoginDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Account;
import model.CustomerLogin;
import util.AlertUtil;

public class CustomerRegisterUI {

    private VBox root = new VBox(22);

    public CustomerRegisterUI(Stage stage) {

        root.setAlignment(Pos.CENTER);

        root.setFillWidth(false);

        root.setPadding(new Insets(40));

        root.setStyle(
                "-fx-background-color:#0b1120;"
        );

        // BACK BUTTON

        Button backBtn =
                new Button("← Back");

        backBtn.setStyle(
        "-fx-background-color:#334155;" +
        "-fx-text-fill:white;" +
        "-fx-font-size:14px;" +
        "-fx-font-weight:bold;" +
        "-fx-background-radius:10;" +
        "-fx-cursor:hand;"
);

        backBtn.setOnAction(e -> {

            LoginUI ui =
                    new LoginUI(stage);

            stage.getScene().setRoot(
        ui.getView()
);
        });

        // TITLE

        Label title =
                new Label("Customer Registration");

        title.setTextFill(Color.WHITE);

        title.setStyle(
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;"
        );

        // ACCOUNT NUMBER

        TextField accountField =
                createField(
                        "Enter Account Number"
                );

        // USERNAME

        TextField username =
                createField(
                        "Create Username"
                );

        // PASSWORD

        PasswordField password =
                createPassword(
                        "Create Password"
                );

        // CONFIRM PASSWORD

        PasswordField confirm =
                createPassword(
                        "Confirm Password"
                );

        // REGISTER BUTTON

        Button register =
                createButton(
                        "REGISTER",
                        "#f59e0b"
                );

        register.setOnAction(e -> {

            try {

                long accNo =
                        Long.parseLong(
                                accountField.getText()
                        );

                AccountDAO accountDAO =
                        new AccountDAO();

                Account account =
                        accountDAO.getAccountById(accNo);

                if (account == null) {

                    AlertUtil.showError(
                            "Account Not Found"
                    );

                    return;
                }

                if (
                        !password.getText().equals(
                                confirm.getText()
                        )
                ) {

                    AlertUtil.showError(
                            "Passwords Do Not Match"
                    );

                    return;
                }

                CustomerLogin login =
                        new CustomerLogin();

                login.setAccountId(accNo);

                login.setUsername(
                        username.getText()
                );

                login.setPassword(
                        password.getText()
                );

                CustomerLoginDAO dao =
                        new CustomerLoginDAO();

                if (dao.registerCustomer(login)) {

                    AlertUtil.showInfo(
                            "Registration Successful"
                    );

                 CustomerLoginUI loginUI =
                new CustomerLoginUI(stage);

                stage.getScene().setRoot(
                loginUI.getView()
                );

                } else {

                    AlertUtil.showError(
                            "Registration Failed"
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                AlertUtil.showError(
                        "Invalid Input"
                );
            }
        });

        // ADD COMPONENTS

        root.getChildren().addAll(
                backBtn,
                title,
                accountField,
                username,
                password,
                confirm,
                register
        );
    }

    // FIELD STYLE

    private TextField createField(String text) {

        TextField field =
                new TextField();

        field.setPromptText(text);

        field.setMaxWidth(260);

        field.setPrefWidth(260);

        field.setPrefHeight(44);

        field.setStyle(
                "-fx-background-color:#1e293b;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#94a3b8;" +
                "-fx-font-size:15px;" +
                "-fx-background-radius:12;"
        );

        return field;
    }

    // PASSWORD STYLE

    private PasswordField createPassword(
            String text
    ) {

        PasswordField field =
                new PasswordField();

        field.setPromptText(text);

        field.setMaxWidth(260);

        field.setPrefWidth(260);

        field.setPrefHeight(44);

        field.setStyle(
                "-fx-background-color:#1e293b;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#94a3b8;" +
                "-fx-font-size:15px;" +
                "-fx-background-radius:12;"
        );

        return field;
    }

    // BUTTON STYLE

    private Button createButton(
            String text,
            String color
    ) {

        Button btn =
                new Button(text);

        btn.setMaxWidth(260);

        btn.setPrefWidth(260);

        btn.setPrefHeight(44);

        btn.setStyle(
        "-fx-background-color:" + color + ";" +
        "-fx-text-fill:white;" +
        "-fx-font-size:15px;" +
        "-fx-font-weight:bold;" +
        "-fx-background-radius:12;" +
        "-fx-cursor:hand;"
);

        return btn;
    }

    public Parent getView() {
        return root;
 
    }
}