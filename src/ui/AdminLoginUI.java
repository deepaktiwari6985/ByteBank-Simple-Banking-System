package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import util.AlertUtil;

public class AdminLoginUI {

    private VBox root = new VBox(22);

    public AdminLoginUI(Stage stage) {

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
                new Label("Admin Login");

        title.setTextFill(Color.WHITE);

        title.setStyle(
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;"
        );

        // USERNAME

        TextField username =
                createField(
                        "Enter Username"
                );

        // PASSWORD

        PasswordField password =
        createPassword(
                "Enter Password"
        );

TextField visiblePassword =
        createField(
                "Enter Password"
        );

visiblePassword.setManaged(false);

visiblePassword.setVisible(false);

// BIND TEXT

visiblePassword.textProperty().bindBidirectional(
        password.textProperty()
);

// SHOW PASSWORD CHECKBOX

CheckBox showPassword =
        new CheckBox("Show Password");

showPassword.setTextFill(
        Color.WHITE
);

showPassword.setStyle(
        "-fx-font-size:14px;"
);

showPassword.setOnAction(e -> {

    if (showPassword.isSelected()) {

        visiblePassword.setVisible(true);

        visiblePassword.setManaged(true);

        password.setVisible(false);

        password.setManaged(false);

    } else {

        password.setVisible(true);

        password.setManaged(true);

        visiblePassword.setVisible(false);

        visiblePassword.setManaged(false);
    }
});

        // LOGIN BUTTON

        Button login =
                createButton(
                        "LOGIN",
                        "#3b82f6"
                );

        login.setOnAction(e -> {

            if (
                    username.getText().equals("admin")
                            &&
                    password.getText().equals("admin123")
            ) {

                boolean maximized =
        stage.isMaximized();

DashboardUI dashboard =
        new DashboardUI(stage);

stage.getScene().setRoot(
        dashboard.getView()
);

stage.setMaximized(
        maximized
);

            } else {

                AlertUtil.showError(
                        "Invalid Credentials"
                );
            }
        });

        root.getChildren().addAll(
        backBtn,
        title,
        username,
        password,
        visiblePassword,
        showPassword,
        login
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