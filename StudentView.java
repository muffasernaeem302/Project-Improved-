import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

import java.io.InputStream;

public class StudentView {

    public static class Student {
        private String id, name, email, phone;
        public Student(String id, String name, String email, String phone) {
            this.id = id; this.name = name; this.email = email; this.phone = phone;
        }
        public String getId() { return id; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getPhone() { return phone; }
    }

    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    public StudentView() {
        if (studentList.isEmpty()) {
            studentList.add(new Student("101", "Rehan", "rehan@campuscore.edu", "555-0100"));
            studentList.add(new Student("102", "Jane Smith", "jane@campuscore.edu", "555-0101"));
        }
    }

    public ObservableList<Student> getStudentList() {
        return studentList;
    }

    public StackPane getView() {
        StackPane root = new StackPane();

        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(root.widthProperty());
        clip.heightProperty().bind(root.heightProperty());
        root.setClip(clip);

        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/timetable.png");
            if (is != null) {
                Image bgImg = new Image(is);
                bgRegion.setBackground(new Background(new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, true, true))));
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        Timeline zoom = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(bgRegion.scaleXProperty(), 1.0), new KeyValue(bgRegion.scaleYProperty(), 1.0)),
                new KeyFrame(Duration.seconds(20), new KeyValue(bgRegion.scaleXProperty(), 1.1), new KeyValue(bgRegion.scaleYProperty(), 1.1))
        );
        zoom.setAutoReverse(true);
        zoom.setCycleCount(Animation.INDEFINITE);
        zoom.play();

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setStyle("-fx-background-color: transparent;");

        Label header = new Label("Students");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        header.setStyle("-fx-text-fill: WHITE;");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by ID, Name, Email, or Phone...");
        searchBar.setMaxWidth(400);
        searchBar.setStyle("-fx-background-radius: 20; -fx-padding: 10 20;");

        FilteredList<Student> filteredData = new FilteredList<>(studentList, p -> true);
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(student -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lower = newValue.toLowerCase();
                return student.getId().toLowerCase().contains(lower) ||
                        student.getName().toLowerCase().contains(lower) ||
                        student.getEmail().toLowerCase().contains(lower) ||
                        student.getPhone().toLowerCase().contains(lower);
            });
        });

        VBox registrationCard = new VBox(10);
        registrationCard.setPadding(new Insets(20));
        registrationCard.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");

        String labelStyle = "-fx-text-fill: #1a237e; -fx-font-weight: bold;";
        Label lblId = new Label("ID:"); lblId.setStyle(labelStyle);
        Label lblName = new Label("Name:"); lblName.setStyle(labelStyle);
        Label lblEmail = new Label("Email:"); lblEmail.setStyle(labelStyle);
        Label lblPhone = new Label("Phone:"); lblPhone.setStyle(labelStyle);

        HBox inputRow = new HBox(10);
        inputRow.setAlignment(Pos.CENTER_LEFT);

        TextField idField = new TextField(); idField.setPromptText("ID");
        TextField nameField = new TextField(); nameField.setPromptText("Full Name");
        TextField emailField = new TextField(); emailField.setPromptText("Email");
        TextField phoneField = new TextField(); phoneField.setPromptText("Phone");

        Button addBtn = new Button("Add Student");
        addBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15;");

        inputRow.getChildren().addAll(lblId, idField, lblName, nameField, lblEmail, emailField, lblPhone, phoneField, addBtn);

        Label cardTitle = new Label("Register New Student:");
        cardTitle.setStyle("-fx-text-fill: #1a237e; -fx-font-weight: bold; -fx-font-size: 14px;");
        registrationCard.getChildren().addAll(cardTitle, inputRow);

        // --- UPDATED TABLE VIEW WITH TRANSPARENCY AND BLACK PLACEHOLDER ---
        TableView<Student> table = new TableView<>(filteredData);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(400);

        // Styling for: transparent background, black headers, and black "No content" text
        table.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.3); " + // Transparent body
                        "-fx-control-inner-background: transparent; " +      // Transparent inner
                        "-fx-background-insets: 0; " +
                        ".column-header-background { -fx-background-color: rgba(255, 255, 255, 0.5); } " +
                        ".column-header .label { -fx-text-fill: BLACK; -fx-font-weight: bold; } " +
                        ".placeholder .label { -fx-text-fill: BLACK; -fx-font-weight: bold; -fx-font-size: 16px; }"
        );

        TableColumn<Student, String> col1 = new TableColumn<>("ID");
        col1.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Student, String> col2 = new TableColumn<>("Name");
        col2.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<Student, String> col3 = new TableColumn<>("Email");
        col3.setCellValueFactory(new PropertyValueFactory<>("email"));
        TableColumn<Student, String> col4 = new TableColumn<>("Phone");
        col4.setCellValueFactory(new PropertyValueFactory<>("phone"));

        table.getColumns().addAll(col1, col2, col3, col4);

        Button removeBtn = new Button("Remove Selected Student");
        removeBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15;");
        HBox bottomBox = new HBox(removeBtn);
        bottomBox.setAlignment(Pos.CENTER_RIGHT);

        addBtn.setOnAction(e -> {
            if(!idField.getText().isEmpty()) {
                studentList.add(new Student(idField.getText(), nameField.getText(), emailField.getText(), phoneField.getText()));
                idField.clear(); nameField.clear(); emailField.clear(); phoneField.clear();
            }
        });

        removeBtn.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) studentList.remove(selected);
        });

        mainLayout.getChildren().addAll(header, searchBar, registrationCard, table, bottomBox);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        root.getChildren().addAll(bgRegion, scrollPane);

        return root;
    }
}