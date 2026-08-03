package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.LoginUI;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {

        // =========================
        // LOGIN UI
        // =========================

        LoginUI login =
                new LoginUI(primaryStage);

        // =========================
        // MAIN SCENE
        // =========================

        Scene scene =
                new Scene(
                        login.getView(),
                        1400,
                        850
                );

        // =========================
        // STAGE SETTINGS
        // =========================

        primaryStage.setTitle(
                "ByteBank - A Simple Banking System"
        );

        primaryStage.setScene(scene);

        primaryStage.setMinWidth(1200);

        primaryStage.setMinHeight(750);

        primaryStage.centerOnScreen();

        primaryStage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}