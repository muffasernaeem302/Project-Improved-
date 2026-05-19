import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.File;
import java.io.InputStream;

public class ProfileView {

    // --- STATIC DATA: Persists between dashboard navigation ---
    private static Image profilePic = null;
    private static String savedName = "";
    private static String savedEmail = "rehan007sagheer@gmail.com";
    private static String savedDept = "Computer Science";
    private static String savedPhone = "0311-7405262";
    private static String savedRoleInfo = "Bachelors in CS";

    private StackPane avatarWrapper;
    private Label nameDisplay, emailDisplay, deptDisplay, roleSpecificDisplay, phoneDisplay;

    public StackPane getView(String username, String role) {
        if (savedName.isEmpty()) savedName = username;

        StackPane root = new StackPane();

        // --- 1. BLURRED BACKGROUND LAYER ---
        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/profile.jpg");
            if (is != null) {
                Image bgImg = new Image(is);
                BackgroundImage bImg = new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));

                bgRegion.setBackground(new Background(bImg));
                bgRegion.setEffect(new GaussianBlur(20));
            } else {
                bgRegion.setStyle("-fx-background-color: #f5f6fa;");
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        // Slight overlay to help the white card pop
        Region overlay = new Region();
        overlay.setStyle("-fx-background-color: rgba(255, 255, 255, 0.1);");

        // --- 2. MAIN CONTENT LAYER ---
        VBox mainContent = new VBox(20);
        mainContent.setAlignment(Pos.CENTER);
        mainContent.setPadding(new Insets(40));

        // Profile Avatar Wrapper
        avatarWrapper = new StackPane();
        updateAvatarDisplay();

        Button addPicBtn = new Button("Change Photo");
        addPicBtn.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-background-radius: 15; -fx-padding: 8 15;");
        addPicBtn.setOnAction(e -> handleImageUpload());

        // --- 3. THE INFO CARD (Opaque) ---
        GridPane infoGrid = new GridPane();
        infoGrid.setAlignment(Pos.CENTER);
        infoGrid.setHgap(30);
        infoGrid.setVgap(15);
        infoGrid.setPadding(new Insets(30, 50, 30, 50));

        infoGrid.setMaxWidth(650);
        infoGrid.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 20; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 15, 0, 0, 5);");

        nameDisplay = createInfoLabel(savedName, true);
        emailDisplay = createInfoLabel(savedEmail, false);
        deptDisplay = createInfoLabel(savedDept, false);
        phoneDisplay = createInfoLabel(savedPhone, false);
        roleSpecificDisplay = createInfoLabel(savedRoleInfo, false);

        addLabelToGrid(infoGrid, "Full Name:", 0);
        infoGrid.add(nameDisplay, 1, 0);
        addLabelToGrid(infoGrid, "Role:", 1);
        infoGrid.add(new Label(role != null ? role : "Student"), 1, 1);
        addLabelToGrid(infoGrid, "Email:", 2);
        infoGrid.add(emailDisplay, 1, 2);
        addLabelToGrid(infoGrid, "Department:", 3);
        infoGrid.add(deptDisplay, 1, 3);
        addLabelToGrid(infoGrid, "Contact:", 4);
        infoGrid.add(phoneDisplay, 1, 4);
        addLabelToGrid(infoGrid, "Student".equalsIgnoreCase(role) ? "Degree Program:" : "Course:", 5);
        infoGrid.add(roleSpecificDisplay, 1, 5);

        // --- 4. ACTION BUTTONS ---
        HBox actions = new HBox(20);
        actions.setAlignment(Pos.CENTER);

        String btnStyle = "-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 25; -fx-background-radius: 5;";

        Button editBtn = new Button("Edit Profile Details");
        editBtn.setStyle(btnStyle);
        editBtn.setOnAction(e -> showEditDialog(role));

        Button passBtn = new Button("Change Password");
        passBtn.setStyle(btnStyle);
        passBtn.setOnAction(e -> showPasswordDialog());

        actions.getChildren().addAll(editBtn, passBtn);

        mainContent.getChildren().addAll(avatarWrapper, addPicBtn, infoGrid, actions);

        // Add layers to StackPane (Bottom to Top)
        root.getChildren().addAll(bgRegion, overlay, mainContent);

        return root;
    }

    // --- AVATAR DISPLAY (Perfect Circle Fix) ---
    private void updateAvatarDisplay() {
        avatarWrapper.getChildren().clear();

        // Using a Circle with an ImagePattern ensures 1:1 ratio and no stretching
        Circle circle = new Circle(75); // Radius 75 = 150px Diameter
        circle.setStroke(Color.WHITE);
        circle.setStrokeWidth(3);

        if (profilePic != null) {
            circle.setFill(new ImagePattern(profilePic));
            avatarWrapper.getChildren().add(circle);
        } else {
            // Default Silhouette Logic
            circle.setFill(Color.WHITE);
            circle.setStroke(Color.web("#dcdde1"));

            Circle head = new Circle(25, Color.web("#bdc3c7"));
            head.setTranslateY(-15);
            Circle body = new Circle(50, Color.web("#bdc3c7"));
            body.setTranslateY(55);

            StackPane defaultIcon = new StackPane(circle, head, body);

            // Mask the silhouette parts to the circular boundary
            Circle clipPath = new Circle(75, 75, 75);
            defaultIcon.setClip(clipPath);

            avatarWrapper.getChildren().add(defaultIcon);
        }
    }

    private void handleImageUpload() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            profilePic = new Image(file.toURI().toString());
            updateAvatarDisplay();
        }
    }

    private void addLabelToGrid(GridPane grid, String text, int row) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14px;");
        grid.add(l, 0, row);
    }

    private Label createInfoLabel(String text, boolean bold) {
        Label l = new Label(text);
        if (bold) l.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        else l.setFont(Font.font("Arial", 16));
        return l;
    }

    private void showEditDialog(String role) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Edit Profile");
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));

        TextField nameIn = new TextField(savedName);
        TextField emailIn = new TextField(savedEmail);
        TextField deptIn = new TextField(savedDept);
        TextField phoneIn = new TextField(savedPhone);
        TextField roleIn = new TextField(savedRoleInfo);

        Button save = new Button("Save Changes");
        save.setMaxWidth(Double.MAX_VALUE);
        save.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white;");

        save.setOnAction(e -> {
            savedName = nameIn.getText();
            savedEmail = emailIn.getText();
            savedDept = deptIn.getText();
            savedPhone = phoneIn.getText();
            savedRoleInfo = roleIn.getText();

            nameDisplay.setText(savedName);
            emailDisplay.setText(savedEmail);
            deptDisplay.setText(savedDept);
            phoneDisplay.setText(savedPhone);
            roleSpecificDisplay.setText(savedRoleInfo);
            popup.close();
        });

        content.getChildren().addAll(
                new Label("Full Name"), nameIn,
                new Label("Email"), emailIn,
                new Label("Department"), deptIn,
                new Label("Phone"), phoneIn,
                new Label("Student".equalsIgnoreCase(role) ? "Degree Program" : "Assigned Course"), roleIn,
                save
        );

        popup.setScene(new Scene(content, 350, 500));
        popup.showAndWait();
    }

    private void showPasswordDialog() {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Change Password");
        VBox content = new VBox(15);
        content.setPadding(new Insets(20));

        PasswordField p1 = new PasswordField(); p1.setPromptText("Current Password");
        PasswordField p2 = new PasswordField(); p2.setPromptText("New Password");
        Button btn = new Button("Update Password");
        btn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white;");
        btn.setMaxWidth(Double.MAX_VALUE);

        btn.setOnAction(e -> popup.close());
        content.getChildren().addAll(new Label("Security Update"), p1, p2, btn);
        popup.setScene(new Scene(content, 300, 250));
        popup.showAndWait();
    }
}