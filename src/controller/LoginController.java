package controller;

import javafx.stage.Stage;
import ui.DashboardUI;
import util.AlertUtil;

public class LoginController {

    public void login(String username, String password, Stage stage) {

        if (username.equals("admin") &&
                password.equals("admin123")) {

            DashboardUI dashboard = new DashboardUI(stage);

            stage.getScene().setRoot(dashboard.getView());

        } else {
            AlertUtil.showError("Invalid Username or Password");
        }
    }
}
