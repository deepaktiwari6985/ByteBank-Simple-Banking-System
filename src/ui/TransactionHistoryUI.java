package ui;

import dao.TransactionDAO;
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
import model.Transaction;

import java.time.LocalDateTime;

public class TransactionHistoryUI {

    private BorderPane root = new BorderPane();

    public TransactionHistoryUI(Stage stage) {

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
        // DAO
        // =========================

        TransactionDAO dao =
                new TransactionDAO();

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

        // BACK ACTION

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label("Transaction History");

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
        // TABLE CARD
        // =========================

        VBox tableCard =
                new VBox(20);

        tableCard.setPadding(
                new Insets(25)
        );

        tableCard.setStyle(
        "-fx-background-color:#111827;" +
        "-fx-background-radius:18;" +
        "-fx-effect:dropshadow(gaussian,rgba(0,0,0,0.25),8,0,0,3);"
);
        Label tableTitle =
                new Label("Recent Transactions");

        tableTitle.setTextFill(Color.WHITE);


       tableTitle.setStyle(
        "-fx-text-fill:white;" +
        "-fx-font-size:24px;" +
        "-fx-font-weight:900;"
);
        // =========================
        // TABLE
        // =========================

        TableView<Transaction> table =
                new TableView<>();

        table.setPrefHeight(700);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-control-inner-background:white;" +
                "-fx-table-cell-border-color:#d1d5db;" +
                "-fx-font-size:15px;"
        );

        // HEADER STYLE

        table.widthProperty().addListener(
                (observable, oldValue, newValue) -> {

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
                new TableColumn<>("Transaction ID");

        idCol.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Transaction, Long> accCol =
                new TableColumn<>("Account No");

        accCol.setCellValueFactory(
                new PropertyValueFactory<>("accountId")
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

        TableColumn<Transaction, LocalDateTime> dateCol =
                new TableColumn<>("Date");

        dateCol.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        table.getColumns().add(idCol);
        table.getColumns().add(accCol);
        table.getColumns().add(typeCol);
        table.getColumns().add(amountCol);
        table.getColumns().add(dateCol);

        // =========================
        // MYSQL DATA
        // =========================

        ObservableList<Transaction> list =
                FXCollections.observableArrayList();

        try {

            list.addAll(
                    dao.getAllTransactions()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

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