package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class LoginUI {

    private BorderPane root = new BorderPane();

    public LoginUI(Stage stage) {

        HBox container = new HBox();

        // REMOVE WHITE GAP

        container.setSpacing(0);

        container.setStyle(
                "-fx-background-color:#0f172a;"
        );

        // =========================
        // LEFT IMAGE SECTION
        // =========================

        VBox left = new VBox();

        left.setPrefWidth(800);

        Image image = new Image(
                "file:D:/MyProjects/ByteBank/resources/images/deepak.png"
        );

        ImageView imageView =
                new ImageView(image);

        imageView.setFitWidth(800);

        imageView.setFitHeight(900);

        imageView.setPreserveRatio(false);

        left.getChildren().add(imageView);

        // =========================
        // RIGHT PANEL
        // =========================

        VBox right = new VBox(25);

        right.setAlignment(Pos.CENTER);

        right.setPadding(new Insets(40));

        right.setPrefWidth(600);

        right.setStyle(
                "-fx-background-color:#0f172a;"
        );

        // =========================
        // TITLE
        // =========================

        Label title =
                new Label("ByteBank");

        title.setTextFill(Color.WHITE);

        title.setStyle(
                "-fx-font-size:40px;" +
                "-fx-font-weight:bold;"
        );

        // =========================
        // SUBTITLE
        // =========================

        Label subtitle =
                new Label(
                        "A Simple Banking System"
                );

        subtitle.setTextFill(Color.LIGHTGRAY);

        subtitle.setStyle(
                "-fx-font-size:16px;"
        );

        // =========================
        // ADMIN LOGIN BUTTON
        // =========================

        Button adminBtn =
                createButton(
                        "ADMIN LOGIN",
                        "#3b82f6"
                );

        adminBtn.setOnAction(e -> {

            AdminLoginUI ui =
                    new AdminLoginUI(stage);

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        // =========================
        // CUSTOMER LOGIN BUTTON
        // =========================

        Button customerBtn =
                createButton(
                        "CUSTOMER LOGIN",
                        "#22c55e"
                );

        customerBtn.setOnAction(e -> {

            CustomerLoginUI ui =
                    new CustomerLoginUI(stage);

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        // =========================
        // CUSTOMER REGISTER BUTTON
        // =========================

        Button registerBtn =
                createButton(
                        "CUSTOMER REGISTER",
                        "#f59e0b"
                );

        registerBtn.setOnAction(e -> {

            CustomerRegisterUI ui =
                    new CustomerRegisterUI(stage);

            stage.getScene().setRoot(
                    ui.getView()
            );
        });

        // =========================
        // ADD COMPONENTS
        // =========================

        right.getChildren().addAll(
                title,
                subtitle,
                adminBtn,
                customerBtn,
                registerBtn
        );

        container.getChildren().addAll(
                left,
                right
        );

        HBox.setHgrow(
                left,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                right,
                Priority.ALWAYS
        );

        root.setCenter(container);
    }

    // =========================
    // BUTTON STYLE
    // =========================

    private Button createButton(
            String text,
            String color
    ) {

        Button btn =
                new Button(text);

        btn.setPrefWidth(320);

        btn.setPrefHeight(50);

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