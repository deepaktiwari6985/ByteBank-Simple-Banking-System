package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class HeaderBar extends HBox {

    public HeaderBar() {

        setPadding(new Insets(15, 25, 15, 25));

        setAlignment(Pos.CENTER_LEFT);

        setSpacing(20);

        setPrefHeight(80);

        setStyle(
                "-fx-background-color:#1e293b;"
        );

        // Title
        Label title = new Label("ByteBank");

        title.setStyle(
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;"
        );

        title.setTextFill(Color.WHITE);

        // Search Bar
        TextField searchField = new TextField();

        searchField.setPromptText(
                "Search Account Number..."
        );

        searchField.setPrefWidth(300);

        searchField.setStyle(
                "-fx-background-color:#334155;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:gray;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10;"
        );

        Button searchBtn = new Button("Search");

        searchBtn.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 20 10 20;"
        );

        // Spacer
        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Admin Info
        VBox adminBox = new VBox(5);

        adminBox.setAlignment(Pos.CENTER_RIGHT);

        Label adminName = new Label("Admin");

        adminName.setTextFill(Color.WHITE);

        adminName.setStyle(
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label role = new Label("System Administrator");

        role.setTextFill(Color.LIGHTGRAY);

        adminBox.getChildren().addAll(adminName, role);

        // Notification Button
        Button notifyBtn = new Button("🔔");

        notifyBtn.setStyle(
                "-fx-background-color:#334155;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:18px;" +
                "-fx-background-radius:50%;" +
                "-fx-min-width:45px;" +
                "-fx-min-height:45px;"
        );

        // Logout Button
        Button logoutBtn = new Button("Logout");

        logoutBtn.setStyle(
                "-fx-background-color:#ef4444;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 20 10 20;"
        );

        // Hover Effects
        addHoverEffect(searchBtn, "#2563eb");

        addHoverEffect(logoutBtn, "#dc2626");

        getChildren().addAll(
                title,
                searchField,
                searchBtn,
                spacer,
                notifyBtn,
                adminBox,
                logoutBtn
        );
    }

    private void addHoverEffect(Button button,
                                String hoverColor) {

        String normalStyle = button.getStyle();

        button.setOnMouseEntered(e -> {

            button.setStyle(
                    normalStyle +
                    "-fx-background-color:" +
                    hoverColor + ";"
            );
        });

        button.setOnMouseExited(e -> {

            button.setStyle(normalStyle);
        });
    }
}