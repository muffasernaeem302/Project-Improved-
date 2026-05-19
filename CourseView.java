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

public class CourseView {

    // Course Data Class
    public static class Course {
        private String code, title, dept, instructor, credits;
        public Course(String code, String title, String dept, String instructor, String credits) {
            this.code = code; this.title = title; this.dept = dept;
            this.instructor = instructor; this.credits = credits;
        }
        public String getCode() { return code; }
        public String getTitle() { return title; }
        public String getDept() { return dept; }
        public String getInstructor() { return instructor; }
        public String getCredits() { return credits; }
    }

    private final ObservableList<Course> masterData = FXCollections.observableArrayList();

    public CourseView() {
        if (masterData.isEmpty()) {
            masterData.add(new Course("CS101", "Object Oriented Programming", "Computer Science", "Dr. Smith", "3"));
        }
    }

    public ObservableList<Course> getCourseList() {
        return masterData;
    }

    public StackPane getView() {
        StackPane root = new StackPane();

        // --- 1. ANIMATED BACKGROUND ---
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(root.widthProperty());
        clip.heightProperty().bind(root.heightProperty());
        root.setClip(clip);

        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/course.png");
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
                new KeyFrame(Duration.seconds(20), new KeyValue(bgRegion.scaleXProperty(), 1.12), new KeyValue(bgRegion.scaleYProperty(), 1.12))
        );
        zoom.setAutoReverse(true);
        zoom.setCycleCount(Animation.INDEFINITE);
        zoom.play();

        // --- 2. MAIN LAYOUT ---
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setStyle("-fx-background-color: transparent;");

        Label header = new Label("Enrolled Courses");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        header.setStyle("-fx-text-fill: WHITE;");

        // --- 3. SEARCH BAR ---
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by Code, Title, or Instructor...");
        searchBar.setMaxWidth(Double.MAX_VALUE);
        searchBar.setStyle("-fx-background-radius: 20; -fx-padding: 10 20;");

        FilteredList<Course> filteredData = new FilteredList<>(masterData, p -> true);
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(course -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lower = newValue.toLowerCase();
                return course.getCode().toLowerCase().contains(lower) ||
                        course.getTitle().toLowerCase().contains(lower) ||
                        course.getInstructor().toLowerCase().contains(lower);
            });
        });

        // Registration Card
        VBox registrationCard = new VBox(10);
        registrationCard.setPadding(new Insets(20));
        registrationCard.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10); inputGrid.setVgap(10);

        // --- STYLED LABELS FOR FIELDS ---
        String labelStyle = "-fx-text-fill: #1a237e; -fx-font-weight: bold;";
        Label lblCode = new Label("Code:"); lblCode.setStyle(labelStyle);
        Label lblTitle = new Label("Title:"); lblTitle.setStyle(labelStyle);
        Label lblDept = new Label("Dept:"); lblDept.setStyle(labelStyle);
        Label lblInst = new Label("Instructor:"); lblInst.setStyle(labelStyle);
        Label lblCred = new Label("Credits:"); lblCred.setStyle(labelStyle);

        TextField codeF = new TextField(); codeF.setPromptText("Code");
        TextField titleF = new TextField(); titleF.setPromptText("Course Title");
        TextField deptF = new TextField(); deptF.setPromptText("Department");
        TextField instF = new TextField(); instF.setPromptText("Instructor");
        TextField credF = new TextField(); credF.setPromptText("Credits");

        Button addBtn = new Button("Add Course");
        addBtn.setPrefWidth(180);
        addBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10;");

        // Row 0
        inputGrid.add(lblCode, 0, 0); inputGrid.add(codeF, 1, 0);
        inputGrid.add(lblTitle, 2, 0); inputGrid.add(titleF, 3, 0);
        inputGrid.add(lblDept, 4, 0); inputGrid.add(deptF, 5, 0);
        // Row 1
        inputGrid.add(lblInst, 0, 1); inputGrid.add(instF, 1, 1);
        inputGrid.add(lblCred, 2, 1); inputGrid.add(credF, 3, 1);
        inputGrid.add(addBtn, 5, 1);

        Label cardHeader = new Label("Create New Course:");
        cardHeader.setStyle("-fx-text-fill: #1a237e; -fx-font-weight: bold; -fx-font-size: 14px;");
        registrationCard.getChildren().addAll(cardHeader, inputGrid);

        // --- 4. TABLE VIEW ---
        TableView<Course> table = new TableView<>(filteredData);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(400);

        TableColumn<Course, String> c1 = new TableColumn<>("Code");
        c1.setCellValueFactory(new PropertyValueFactory<>("code"));
        TableColumn<Course, String> c2 = new TableColumn<>("Title");
        c2.setCellValueFactory(new PropertyValueFactory<>("title"));
        TableColumn<Course, String> c3 = new TableColumn<>("Department");
        c3.setCellValueFactory(new PropertyValueFactory<>("dept"));
        TableColumn<Course, String> c4 = new TableColumn<>("Instructor");
        c4.setCellValueFactory(new PropertyValueFactory<>("instructor"));
        TableColumn<Course, String> c5 = new TableColumn<>("Credits");
        c5.setCellValueFactory(new PropertyValueFactory<>("credits"));

        table.getColumns().addAll(c1, c2, c3, c4, c5);

        // --- 5. REMOVE BUTTON ---
        Button removeBtn = new Button("Remove Selected Course");
        removeBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15;");
        HBox bottomBox = new HBox(removeBtn);
        bottomBox.setAlignment(Pos.CENTER_RIGHT);

        // --- 6. LOGIC ---
        addBtn.setOnAction(e -> {
            if(!codeF.getText().isEmpty() && !titleF.getText().isEmpty()) {
                masterData.add(new Course(codeF.getText(), titleF.getText(), deptF.getText(), instF.getText(), credF.getText()));
                codeF.clear(); titleF.clear(); deptF.clear(); instF.clear(); credF.clear();
            }
        });

        removeBtn.setOnAction(e -> {
            Course selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) masterData.remove(selected);
        });

        mainLayout.getChildren().addAll(header, searchBar, registrationCard, table, bottomBox);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        root.getChildren().addAll(bgRegion, scrollPane);

        return root;
    }
}