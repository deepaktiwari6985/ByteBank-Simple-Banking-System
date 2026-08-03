package ui;

import dao.TransactionDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Transaction;

public class CustomerTransactionsUI {

    private BorderPane root =
            new BorderPane();

    public CustomerTransactionsUI(Stage stage,
                                  long accountId) {

        // =========================
        // ROOT BACKGROUND
        // =========================

        root.setStyle(
                "-fx-background-color:#f3f4f6;"
        );

        // =========================
        // SIDEBAR
        // =========================

        CustomerSidebar sidebar =
                new CustomerSidebar(
                        stage,
                        accountId
                );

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

        // BACK ACTION

        backBtn.setOnAction(e -> {

            CustomerDashboardUI dashboard =
                    new CustomerDashboardUI(
                            stage,
                            accountId
                    );

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label pageTitle =
                new Label(
                        "Transaction History"
                );

        pageTitle.setTextFill(
                Color.BLACK
        );

        pageTitle.setStyle(
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                backBtn,
                pageTitle
        );

        // =========================
        // TABLE CARD
        // =========================

        VBox tableCard =
                new VBox(20);

        tableCard.setPadding(
                new Insets(25)
        );

        tableCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:18;"
        );

        Label tableTitle =
                new Label(
                        "Recent Transactions"
                );

        tableTitle.setStyle(
                "-fx-text-fill:black;" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:900;"
        );

        // =========================
        // TABLE
        // =========================

        TableView<Transaction> table =
                new TableView<>();

        table.setPrefHeight(600);

        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-control-inner-background:white;" +
                "-fx-table-cell-border-color:#d1d5db;" +
                "-fx-font-size:14px;"
        );

        // HEADER STYLE

        table.widthProperty().addListener(
                (obs, oldVal, newVal) -> {

                    table.lookupAll(
                            ".column-header-background"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    table.lookupAll(
                            ".column-header"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-background-color:#f3f4f6;"
                            )
                    );

                    table.lookupAll(
                            ".column-header .label"
                    ).forEach(node ->

                            node.setStyle(
                                    "-fx-text-fill:#1f2937;" +
                                    "-fx-font-size:14px;" +
                                    "-fx-font-weight:bold;"
                            )
                    );
                }
        );

        // =========================
        // COLUMNS
        // =========================

        TableColumn<Transaction, Integer> idCol =
                new TableColumn<>("ID");

        idCol.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Transaction, String> typeCol =
                new TableColumn<>("Type");

        typeCol.setCellValueFactory(
                new PropertyValueFactory<>("type")
        );

        TableColumn<Transaction, Double> amountCol =
                new TableColumn<>("Amount");

        amountCol.setCellValueFactory(
                new PropertyValueFactory<>("amount")
        );

        TableColumn<Transaction, Object> dateCol =
                new TableColumn<>("Date");

        dateCol.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        table.getColumns().add(idCol);
        table.getColumns().add(typeCol);
        table.getColumns().add(amountCol);
        table.getColumns().add(dateCol);

        // =========================
        // ROW HOVER EFFECT
        // =========================

        table.setRowFactory(tv -> {

            TableRow<Transaction> row =
                    new TableRow<>();

            row.setStyle(
                    "-fx-background-color:white;"
            );

            return row;
        });

        // =========================
        // LOAD TRANSACTIONS
        // =========================

        TransactionDAO dao =
                new TransactionDAO();

        ObservableList<Transaction> list =
                FXCollections.observableArrayList(
                        dao.getTransactions(
                                accountId
                        )
                );

        table.setItems(list);

        // =========================
        // ADD COMPONENTS
        // =========================

        tableCard.getChildren().addAll(
                tableTitle,
                table
        );

        content.getChildren().addAll(
                header,
                tableCard
        );

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);
    }

    public Parent getView() {
        return root;
    }
}