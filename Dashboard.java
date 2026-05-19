import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.InputStream;

public class Dashboard {

    private Stage stage;
    private BorderPane mainLayout;
    private StackPane contentArea;
    private String currentUser;
    private String currentRole;

    // Persistent View Instances to prevent data loss during navigation
    private StudentView studentView = new StudentView();
    private TeacherView teacherView = new TeacherView();
    private CourseView courseView = new CourseView();
    private DepartmentView departmentView = new DepartmentView();
    private ScheduleView scheduleView = new ScheduleView();
    private CampusMapView campusMapView = new CampusMapView();
    private ProfileView profileView = new ProfileView();

    public void start(Stage stage, String username, String role) {
        this.stage = stage;
        this.currentUser = (username == null || username.isEmpty()) ? "Administrator" : username;
        this.currentRole = (role == null || role.isEmpty()) ? "Administrator" : role;

        // --- 1. ANIMATED BACKGROUND LAYER ---
        StackPane root = new StackPane();

        // Clip to ensure background doesn't bleed out during zoom
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(root.widthProperty());
        clip.heightProperty().bind(root.heightProperty());
        root.setClip(clip);

        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/dash.jpeg");
            if (is != null) {
                bgRegion.setBackground(new Background(new BackgroundImage(new Image(is),
                        BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, true, true))));
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        // Slow Zoom Animation
        Timeline zoom = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(bgRegion.scaleXProperty(), 1.0), new KeyValue(bgRegion.scaleYProperty(), 1.0)),
                new KeyFrame(Duration.seconds(20), new KeyValue(bgRegion.scaleXProperty(), 1.1), new KeyValue(bgRegion.scaleYProperty(), 1.1))
        );
        zoom.setAutoReverse(true);
        zoom.setCycleCount(Animation.INDEFINITE);
        zoom.play();

        // --- 2. UI LAYOUT ---
        mainLayout = new BorderPane();
        contentArea = new StackPane();
        // Made the area slightly transparent so background is visible but text is readable
        contentArea.setStyle("-fx-background-color: rgba(245, 246, 250, 0.1);");

        showHomeView();

        mainLayout.setTop(createTopNavbar());
        mainLayout.setCenter(contentArea);

        // Assembly: Background at the back, MainLayout on top
        root.getChildren().addAll(bgRegion, mainLayout);

        Scene scene = new Scene(root, 1366, 768);
        stage.setTitle("CampusCore - Academic Management System");
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }

    private HBox createTopNavbar() {
        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(15, 30, 15, 30));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #1a237e; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 2);");

        Label brand = new Label("CampusCore");
        brand.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        brand.setTextFill(Color.WHITE);

        HBox navButtons = new HBox(5);
        navButtons.setAlignment(Pos.CENTER);

        String[] menuItems = {"Dashboard", "Students", "Teachers", "Courses", "Departments", "Schedule", "Campus Map", "Profile"};

        for (String item : menuItems) {
            Button btn = new Button(item);
            btn.setCursor(javafx.scene.Cursor.HAND);
            btn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-padding: 10 15; -fx-background-radius: 8;");

            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #283593; -fx-text-fill: white; -fx-padding: 10 15; -fx-background-radius: 8;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-padding: 10 15; -fx-background-radius: 8;"));

            btn.setOnAction(e -> handleNavigation(item));
            navButtons.getChildren().add(btn);
        }

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label userLabel = new Label(currentUser + " | " + currentRole);
        userLabel.setTextFill(Color.WHITE);
        userLabel.setStyle("-fx-font-weight: bold;");

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 18; -fx-background-radius: 5;");
        logoutBtn.setOnAction(e -> handleLogout());

        navbar.getChildren().addAll(brand, navButtons, spacer, userLabel, logoutBtn);
        return navbar;
    }

    private void handleNavigation(String viewName) {
        contentArea.getChildren().clear();

        switch (viewName) {
            case "Dashboard" -> showHomeView();
            case "Students" -> contentArea.getChildren().add(studentView.getView());
            case "Teachers" -> contentArea.getChildren().add(teacherView.getView());
            case "Courses" -> contentArea.getChildren().add(courseView.getView());
            case "Departments" -> contentArea.getChildren().add(departmentView.getView());
            case "Schedule" -> contentArea.getChildren().add(scheduleView.getView());
            case "Campus Map" -> contentArea.getChildren().add(campusMapView.getView());
            case "Profile" -> contentArea.getChildren().add(profileView.getView(currentUser, currentRole));
            default -> showHomeView();
        }
    }

    private void showHomeView() {
        VBox home = new VBox(20);
        home.setPadding(new Insets(40));

        Label welcome = new Label("Welcome back, " + currentUser);
        welcome.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        welcome.setTextFill(Color.WHITE); // Changed to white for visibility on background

        HBox stats = new HBox(20);

        stats.getChildren().addAll(
                createDynamicStatCard("Total Enrolled Students", studentView.getStudentList(), "#4834d4"),
                createDynamicStatCard("Faculty Members", teacherView.getTeacherList(), "#6ab04c"),
                createDynamicStatCard("Active Courses", courseView.getCourseList(), "#f9ca24")
        );

        Label overviewTitle = new Label("System Overview:");
        overviewTitle.setTextFill(Color.WHITE);

        home.getChildren().addAll(welcome, overviewTitle, stats);
        contentArea.getChildren().add(home);
    }

    private VBox createDynamicStatCard(String title, ObservableList<?> list, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(250);
        // Added partial transparency to card
        card.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        Label t = new Label(title);
        Label v = new Label();
        v.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        v.setTextFill(Color.web(color));

        v.textProperty().bind(Bindings.size(list).asString());

        card.getChildren().addAll(t, v);
        return card;
    }

    private void handleLogout() {
        stage.close();
        new Main().start(new Stage());
    }
}