package ui;

import dao.AccountDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Account;

public class CustomersUI {

    private BorderPane root = new BorderPane();

    public CustomersUI(Stage stage) {

        root.setStyle(
                "-fx-background-color:#0b1120;"
        );

        Sidebar sidebar =
                new Sidebar(stage);

        root.setLeft(sidebar);

        VBox container =
                new VBox(20);

        container.setPadding(
                new Insets(25)
        );

        HBox header =
                new HBox(15);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                new Label("Customers");

        title.setTextFill(Color.BLACK);

        title.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        TextField searchField =
                new TextField();

        searchField.setPromptText(
                "Search Customer..."
        );

        searchField.setPrefWidth(250);

        searchField.setStyle(
                "-fx-background-color:#1e293b;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#94a3b8;" +
                "-fx-background-radius:10;"
        );

        header.getChildren().addAll(
                title,
                spacer,
                searchField
        );

        VBox tableCard =
                new VBox(15);

        tableCard.setPadding(
                new Insets(20)
        );

        tableCard.setStyle(
                "-fx-background-color:#111827;" +
                "-fx-background-radius:18;"
        );

        Label tableTitle =
                new Label("All Customer Accounts");

        tableTitle.setTextFill(Color.WHITE);

        tableTitle.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        TableView<Account> table =
                new TableView<>();

        table.setPrefHeight(600);

        TableColumn<Account, Long> idCol =
                new TableColumn<>("Account No");

        idCol.setCellValueFactory(
                new PropertyValueFactory<>("accountId")
        );

        TableColumn<Account, String> nameCol =
                new TableColumn<>("Customer Name");

        nameCol.setCellValueFactory(
                new PropertyValueFactory<>("name")
        );

        TableColumn<Account, String> phoneCol =
                new TableColumn<>("Phone");

        phoneCol.setCellValueFactory(
                new PropertyValueFactory<>("phone")
        );

        TableColumn<Account, String> genderCol =
                new TableColumn<>("Gender");

        genderCol.setCellValueFactory(
                new PropertyValueFactory<>("gender")
        );

        TableColumn<Account, Double> balanceCol =
                new TableColumn<>("Balance");

        balanceCol.setCellValueFactory(
                new PropertyValueFactory<>("balance")
        );

        table.getColumns().add(idCol);
        table.getColumns().add(nameCol);
        table.getColumns().add(phoneCol);
        table.getColumns().add(genderCol);
        table.getColumns().add(balanceCol);

        AccountDAO dao =
                new AccountDAO();

        ObservableList<Account> accounts =
                FXCollections.observableArrayList(
                        dao.getAllAccounts()
                );

        table.setItems(accounts);

        table.setRowFactory(tv -> {

            TableRow<Account> row =
                    new TableRow<>();

            row.setOnMouseClicked(e -> {

                if (!row.isEmpty()) {

                    Account account =
                            row.getItem();

                    AccountDetailsUI details =
                            new AccountDetailsUI(
                                    stage,
                                    account.getAccountId()
                            );

                    stage.getScene().setRoot(
                            details.getView()
                    );
                }
            });

            return row;
        });

        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    ObservableList<Account> filtered =
                            FXCollections.observableArrayList();

                    for (Account acc : accounts) {

                        if (
                                String.valueOf(
                                        acc.getAccountId()
                                ).contains(newValue)

                                ||

                                acc.getName()
                                        .toLowerCase()
                                        .contains(
                                                newValue.toLowerCase()
                                        )
                        ) {

                            filtered.add(acc);
                        }
                    }

                    table.setItems(filtered);
                }
        );

        tableCard.getChildren().addAll(
                tableTitle,
                table
        );

        container.getChildren().addAll(
                header,
                tableCard
        );

        ScrollPane scroll =
                new ScrollPane(container);

        scroll.setFitToWidth(true);

        root.setCenter(scroll);
    }

    public Parent getView() {
        return root;
    }
}