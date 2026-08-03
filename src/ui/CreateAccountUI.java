package ui;

import dao.AccountDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.Account;
import util.AlertUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CreateAccountUI {

    private BorderPane root = new BorderPane();

    public CreateAccountUI(Stage stage) {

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
        // MAIN CONTENT
        // =========================

        VBox content =
                new VBox(20);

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

        backBtn.setOnAction(e -> {

            DashboardUI dashboard =
                    new DashboardUI(stage);

            stage.getScene().setRoot(
                    dashboard.getView()
            );
        });

        Label title =
                new Label("Create New Account");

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
                new Label("Customer Information");

        formTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );

        GridPane grid =
                new GridPane();

        grid.setHgap(20);

        grid.setVgap(18);

        // =========================
        // INPUT FIELDS
        // =========================

        TextField name =
                createField(
                        "Enter Full Name"
                );

        // =========================
        // DATE PICKER
        // =========================

        DatePicker dob =
                new DatePicker();

        dob.setPrefWidth(320);

        dob.setShowWeekNumbers(false);

        styleDatePicker(dob);

        // =========================
        // GENDER
        // =========================

        ComboBox<String> gender =
                new ComboBox<>();

        gender.getItems().addAll(
                "Male",
                "Female",
                "Other"
        );

        gender.setPromptText(
                "Select Gender"
        );

        gender.setPrefWidth(320);

        gender.setPrefHeight(42);

        gender.setStyle(
                "-fx-background-color:white;" +
                "-fx-font-size:14px;" +
                "-fx-background-radius:10;"
        );

        // DROPDOWN ITEMS

        gender.setCellFactory(lv -> {

            ListCell<String> cell =
                    new ListCell<>() {

                        @Override
                        protected void updateItem(
                                String item,
                                boolean empty
                        ) {

                            super.updateItem(
                                    item,
                                    empty
                            );

                            if (empty || item == null) {

                                setText(null);

                            } else {

                                setText(item);

                                setTextFill(
                                        Color.BLACK
                                );

                                setStyle(
                                        "-fx-background-color:white;"
                                );
                            }
                        }
                    };

            return cell;
        });

        // SELECTED VALUE

        gender.setButtonCell(
                new ListCell<>() {

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty
                    ) {

                        super.updateItem(
                                item,
                                empty
                        );

                        if (empty || item == null) {

                            setText(
                                    "Select Gender"
                            );

                            setTextFill(
                                    Color.GRAY
                            );

                        } else {

                            setText(item);

                            setTextFill(
                                    Color.BLACK
                            );
                        }
                    }
                }
        );

        TextField phone =
                createField(
                        "Enter Phone Number"
                );

        // =========================
        // ADDRESS
        // =========================

        TextArea address =
                new TextArea();

        address.setPromptText(
                "Enter Address"
        );

        address.setPrefWidth(320);

        address.setPrefHeight(80);

        address.setStyle(
                "-fx-control-inner-background:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:14px;"
        );

        TextField idProof =
                createField(
                        "Enter Aadhar/PAN"
                );

        TextField deposit =
                createField(
                        "Enter Initial Deposit"
                );

        // =========================
        // LABELS
        // =========================

        Label l1 = createLabel("Full Name");
        Label l2 = createLabel("Date of Birth");
        Label l3 = createLabel("Gender");
        Label l4 = createLabel("Phone Number");
        Label l5 = createLabel("Address");
        Label l6 = createLabel("ID Proof");
        Label l7 = createLabel("Initial Deposit");

        // =========================
        // ADD TO GRID
        // =========================

        grid.add(l1, 0, 0);
        grid.add(name, 1, 0);

        grid.add(l2, 0, 1);
        grid.add(dob, 1, 1);

        grid.add(l3, 0, 2);
        grid.add(gender, 1, 2);

        grid.add(l4, 0, 3);
        grid.add(phone, 1, 3);

        grid.add(l5, 0, 4);
        grid.add(address, 1, 4);

        grid.add(l6, 0, 5);
        grid.add(idProof, 1, 5);

        grid.add(l7, 0, 6);
        grid.add(deposit, 1, 6);

        // =========================
        // CREATE BUTTON
        // =========================

        Button create =
                new Button("Create Account");

        create.setPrefWidth(250);

        create.setPrefHeight(45);

        create.setStyle(
                "-fx-background-color:#3b82f6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        );

        // Hover Effect

        create.setOnMouseEntered(e -> {

            create.setStyle(
                    "-fx-background-color:#2563eb;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        create.setOnMouseExited(e -> {

            create.setStyle(
                    "-fx-background-color:#3b82f6;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:15px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-cursor:hand;"
            );
        });

        create.setOnAction(e -> {

            try {

                if (
                        name.getText().isEmpty()
                                || dob.getValue() == null
                                || gender.getValue() == null
                                || phone.getText().isEmpty()
                                || address.getText().isEmpty()
                                || idProof.getText().isEmpty()
                                || deposit.getText().isEmpty()
                ) {

                    AlertUtil.showError(
                            "Please Fill All Fields"
                    );

                    return;
                }

                Account account =
                        new Account();

                AccountDAO dao =
        new AccountDAO();

account.setAccountId(
        dao.generateAccountNumber()
);

                account.setName(
                        name.getText()
                );

                account.setDob(
                        dob.getValue()
                );

                account.setGender(
                        gender.getValue()
                );

                account.setPhone(
                        phone.getText()
                );

                account.setAddress(
                        address.getText()
                );

                account.setIdProof(
                        idProof.getText()
                );

                account.setBalance(
                        Double.parseDouble(
                                deposit.getText()
                        )
                );

                if (dao.saveAccount(account)) {

                    AlertUtil.showInfo(
                            "Account Created Successfully"
                    );

                    DashboardUI dashboard =
                            new DashboardUI(stage);

                    stage.getScene().setRoot(
                            dashboard.getView()
                    );

                } else {

                    AlertUtil.showError(
                            "Failed To Create Account"
                    );
                }

            } catch (Exception ex) {

                AlertUtil.showError(
                        "Invalid Data"
                );

                ex.printStackTrace();
            }
        });

        VBox buttonBox =
                new VBox(create);

        buttonBox.setAlignment(
                Pos.CENTER
        );

        // =========================
        // ADD EVERYTHING
        // =========================

        formCard.getChildren().addAll(
                formTitle,
                grid,
                buttonBox
        );

        content.getChildren().addAll(
                header,
                formCard
        );

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#f3f4f6;"
        );

        root.setCenter(scroll);
    }

    // =========================
    // LABEL STYLE
    // =========================

    private Label createLabel(
        String text
) {

    Label label =
            new Label(text);

    label.setStyle(
            "-fx-text-fill:#ffffff;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:800;"
    );

    return label;
}
    // =========================
    // TEXTFIELD STYLE
    // =========================

    private TextField createField(
            String prompt
    ) {

        TextField field =
                new TextField();

        field.setPromptText(prompt);

        field.setPrefWidth(320);

        field.setPrefHeight(42);

        field.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:14px;"
        );

        return field;
    }

    // =========================
    // DATE PICKER STYLE
    // =========================

    private void styleDatePicker(
            DatePicker picker
    ) {

        picker.setEditable(true);

        picker.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:10;"
        );

        picker.getEditor().setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:black;" +
                "-fx-prompt-text-fill:#6b7280;"
        );

        String pattern = "dd/MM/yyyy";

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(pattern);

        picker.setConverter(
                new StringConverter<LocalDate>() {

                    @Override
                    public String toString(
                            LocalDate date
                    ) {

                        if (date != null) {

                            return formatter.format(date);
                        }

                        return "";
                    }

                    @Override
                    public LocalDate fromString(
                            String string
                    ) {

                        if (
                                string != null
                                        && !string.isEmpty()
                        ) {

                            return LocalDate.parse(
                                    string,
                                    formatter
                            );
                        }

                        return null;
                    }
                }
        );

        picker.setPromptText(
                "dd/MM/yyyy"
        );

        picker.getEditor().setAlignment(
                Pos.CENTER_LEFT
        );
    }

    public Parent getView() {
        return root;
    }
}