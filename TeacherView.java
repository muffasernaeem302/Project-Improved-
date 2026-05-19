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
import javafx.scene.paint.Color; // Added for color control
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

import java.io.InputStream;

public class TeacherView {

    public static class Teacher {
        private String name, dept, email, phone, course;
        public Teacher(String name, String dept, String email, String phone, String course) {
            this.name = name; this.dept = dept; this.email = email;
            this.phone = phone; this.course = course;
        }
        public String getName() { return name; }
        public String getDept() { return dept; }
        public String getEmail() { return email; }
        public String getPhone() { return phone; }
        public String getCourse() { return course; }
    }

    private final ObservableList<Teacher> teacherList = FXCollections.observableArrayList();

    public TeacherView() {
        if (teacherList.isEmpty()) {
            teacherList.add(new Teacher("Dr. Smith", "Computer Science", "smith@campuscore.edu", "0311-9876543", "Java OOP"));
        }
    }

    public ObservableList<Teacher> getTeacherList() {
        return teacherList;
    }

    public StackPane getView() {
        StackPane root = new StackPane();

        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/teacher.png");
            if (is != null) {
                Image bgImg = new Image(is);
                bgRegion.setBackground(new Background(new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, true, true))));
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setStyle("-fx-background-color: transparent;");

        Label header = new Label("Teachers");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        header.setStyle("-fx-text-fill: WHITE");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by Name, Dept, Email, or Course...");
        searchBar.setMaxWidth(Double.MAX_VALUE);
        searchBar.setStyle("-fx-background-radius: 20; -fx-padding: 10 20; -fx-border-color: #1a237e; -fx-border-radius: 20;");

        FilteredList<Teacher> filteredData = new FilteredList<>(teacherList, p -> true);
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(teacher -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lower = newValue.toLowerCase();
                return teacher.getName().toLowerCase().contains(lower) ||
                        teacher.getDept().toLowerCase().contains(lower) ||
                        teacher.getEmail().toLowerCase().contains(lower) ||
                        teacher.getCourse().toLowerCase().contains(lower);
            });
        });

        VBox registrationCard = new VBox(10);
        registrationCard.setPadding(new Insets(20));
        registrationCard.setStyle("-fx-background-color: rgba(255, 255, 255, 0.85); -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 0);");

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(15); inputGrid.setVgap(10);

        TextField nameField = new TextField(); nameField.setPromptText("Name");
        TextField deptField = new TextField(); deptField.setPromptText("Department");
        TextField emailField = new TextField(); emailField.setPromptText("Email");
        TextField phoneField = new TextField(); phoneField.setPromptText("Phone Number");
        TextField courseField = new TextField(); courseField.setPromptText("Course Assigned");

        Button addBtn = new Button("Add Teacher");
        addBtn.setPrefWidth(150);
        addBtn.setCursor(javafx.scene.Cursor.HAND);
        addBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8; -fx-background-radius: 5;");

        // --- STYLING THE FIELD LABELS ---
        // Creating label objects so we can apply styles to them individually
        Label lblName = new Label("Name:");
        Label lblDept = new Label("Dept:");
        Label lblEmail = new Label("Email:");
        Label lblPhone = new Label("Phone:");
        Label lblCourse = new Label("Course:");
        Label lblTitle = new Label("Register New Faculty:");

        // Applying color (e.g., Dark Blue for high contrast on the 85% white card)
        String labelStyle = "-fx-text-fill: #1a237e; -fx-font-weight: bold;";
        lblName.setStyle(labelStyle);
        lblDept.setStyle(labelStyle);
        lblEmail.setStyle(labelStyle);
        lblPhone.setStyle(labelStyle);
        lblCourse.setStyle(labelStyle);
        lblTitle.setStyle("-fx-text-fill: #1a237e; -fx-font-weight: bold; -fx-font-size: 14px;");

        inputGrid.add(lblName, 0, 0);   inputGrid.add(nameField, 1, 0);
        inputGrid.add(lblDept, 2, 0);   inputGrid.add(deptField, 3, 0);
        inputGrid.add(lblEmail, 4, 0);  inputGrid.add(emailField, 5, 0);
        inputGrid.add(lblPhone, 0, 1);  inputGrid.add(phoneField, 1, 1);
        inputGrid.add(lblCourse, 2, 1); inputGrid.add(courseField, 3, 1);
        inputGrid.add(addBtn, 5, 1);

        registrationCard.getChildren().addAll(lblTitle, inputGrid);

        TableView<Teacher> table = new TableView<>(filteredData);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(450);
        table.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);");

        TableColumn<Teacher, String> col1 = new TableColumn<>("Name");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<Teacher, String> col2 = new TableColumn<>("Department");
        col2.setCellValueFactory(new PropertyValueFactory<>("dept"));
        TableColumn<Teacher, String> col3 = new TableColumn<>("Email");
        col3.setCellValueFactory(new PropertyValueFactory<>("email"));
        TableColumn<Teacher, String> col4 = new TableColumn<>("Phone");
        col4.setCellValueFactory(new PropertyValueFactory<>("phone"));
        TableColumn<Teacher, String> col5 = new TableColumn<>("Course");
        col5.setCellValueFactory(new PropertyValueFactory<>("course"));

        table.getColumns().addAll(col1, col2, col3, col4, col5);

        addBtn.setOnAction(e -> {
            if(!nameField.getText().isEmpty()) {
                teacherList.add(new Teacher(nameField.getText(), deptField.getText(),
                        emailField.getText(), phoneField.getText(), courseField.getText()));
                nameField.clear(); deptField.clear(); emailField.clear(); phoneField.clear(); courseField.clear();
            }
        });

        Button removeBtn = new Button("Remove Selected");
        removeBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 5;");
        removeBtn.setOnAction(e -> {
            Teacher selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) teacherList.remove(selected);
        });

        HBox bottomBox = new HBox(removeBtn);
        bottomBox.setAlignment(Pos.CENTER_RIGHT);

        mainLayout.getChildren().addAll(header, searchBar, registrationCard, table, bottomBox);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        root.getChildren().addAll(bgRegion, scrollPane);
        return root;
    }
}