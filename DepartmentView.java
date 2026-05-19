import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.io.InputStream;

public class DepartmentView {

    // Persistent data list for Departments
    private static final ObservableList<Department> departmentList = FXCollections.observableArrayList(
            new Department("CS", "Computer Science", "Dr. Alan Turing", "Block A, 3rd Floor")
    );

    public StackPane getView() {
        StackPane root = new StackPane();

        // --- Background Layer ---
        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/department.png");
            if (is != null) {
                Image bgImg = new Image(is);
                bgRegion.setBackground(new Background(new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, true, true))));
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: transparent;");

        // --- Header ---
        Label titleLabel = new Label("University Departments");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.WHITE);

        // --- Search Bar ---
        TextField searchField = new TextField();
        searchField.setPromptText("🔍 Search by Code, Name, H.O.D, or Location...");
        searchField.setPrefWidth(500);
        searchField.setPrefHeight(40);
        searchField.setStyle("-fx-background-radius: 20; -fx-border-color: #1a237e; -fx-border-radius: 20; -fx-padding: 0 15;");

        // --- Input Form ---
        VBox formContainer = new VBox(10);
        formContainer.setPadding(new Insets(20));
        formContainer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 5);");

        // --- STYLED LABELS FOR FIELDS ---
        String labelStyle = "-fx-text-fill: #1a237e; -fx-font-weight: bold;";
        Label lblCode = new Label("Code:"); lblCode.setStyle(labelStyle);
        Label lblName = new Label("Name:"); lblName.setStyle(labelStyle);
        Label lblHod = new Label("H.O.D:"); lblHod.setStyle(labelStyle);
        Label lblLoc = new Label("Location:"); lblLoc.setStyle(labelStyle);

        HBox inputRow = new HBox(10);
        inputRow.setAlignment(Pos.CENTER_LEFT);

        TextField codeField = createStyledTextField("Code", 80);
        TextField nameField = createStyledTextField("Department Name", 180);
        TextField hodField = createStyledTextField("H.O.D", 150);
        TextField locField = createStyledTextField("Location", 180);

        Button addBtn = new Button("Add Department");
        addBtn.setCursor(javafx.scene.Cursor.HAND);
        addBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 15;");

        // Assembly of input row with labels
        inputRow.getChildren().addAll(lblCode, codeField, lblName, nameField, lblHod, hodField, lblLoc, locField, addBtn);

        Label formHeader = new Label("Register New Department:");
        formHeader.setStyle("-fx-text-fill: #1a237e; -fx-font-weight: bold; -fx-font-size: 14px;");
        formContainer.getChildren().addAll(formHeader, inputRow);

        // --- Table & Filtering Logic ---
        FilteredList<Department> filteredData = new FilteredList<>(departmentList, p -> true);

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(dept -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String filter = newVal.toLowerCase();

                return dept.getCode().toLowerCase().contains(filter) ||
                        dept.getName().toLowerCase().contains(filter) ||
                        dept.getHod().toLowerCase().contains(filter) ||
                        dept.getLocation().toLowerCase().contains(filter);
            });
        });

        TableView<Department> table = new TableView<>();
        table.setItems(filteredData);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(400);
        table.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);");

        TableColumn<Department, String> dCode = new TableColumn<>("Code");
        dCode.setCellValueFactory(new PropertyValueFactory<>("code"));

        TableColumn<Department, String> dName = new TableColumn<>("Department Name");
        dName.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Department, String> dHod = new TableColumn<>("Head of Dept (H.O.D)");
        dHod.setCellValueFactory(new PropertyValueFactory<>("hod"));

        TableColumn<Department, String> dLoc = new TableColumn<>("Location");
        dLoc.setCellValueFactory(new PropertyValueFactory<>("location"));

        table.getColumns().addAll(dCode, dName, dHod, dLoc);

        // --- Remove Section ---
        HBox footer = new HBox();
        footer.setAlignment(Pos.CENTER_RIGHT);
        Button deleteBtn = new Button("Remove Selected Department");
        deleteBtn.setCursor(javafx.scene.Cursor.HAND);
        deleteBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 5;");

        // --- Actions ---
        addBtn.setOnAction(e -> {
            if (!codeField.getText().isEmpty() && !nameField.getText().isEmpty()) {
                departmentList.add(new Department(
                        codeField.getText(), nameField.getText(),
                        hodField.getText(), locField.getText()
                ));
                codeField.clear(); nameField.clear(); hodField.clear(); locField.clear();
            }
        });

        deleteBtn.setOnAction(e -> {
            Department selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) departmentList.remove(selected);
        });

        footer.getChildren().add(deleteBtn);
        layout.getChildren().addAll(titleLabel, searchField, formContainer, table, footer);

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        root.getChildren().addAll(bgRegion, scrollPane);

        return root;
    }

    private TextField createStyledTextField(String prompt, double width) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefHeight(40);
        tf.setPrefWidth(width);
        tf.setStyle("-fx-background-radius: 5; -fx-border-color: #dcdde1;");
        return tf;
    }
}