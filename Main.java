import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.InputStream;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // --- 1. BACKGROUND LAYER ---
        ImageView bgImage = new ImageView();
        try {
            InputStream bgStream = getClass().getResourceAsStream("/images/bg.png");
            if (bgStream != null) {
                bgImage.setImage(new Image(bgStream));
            }
        } catch (Exception e) {
            System.out.println("Background image not found. Check src/images/bg.png");
        }
        bgImage.setPreserveRatio(false);

        StackPane root = new StackPane();
        bgImage.fitWidthProperty().bind(root.widthProperty());
        bgImage.fitHeightProperty().bind(root.heightProperty());

        // --- 2. DARK OVERLAY (For Readability) ---
        Region overlay = new Region();
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.4);");

        // --- 3. THE LOGIN CARD (Glassmorphism) ---
        VBox loginCard = new VBox(20);
        loginCard.setAlignment(Pos.CENTER);
        loginCard.setMaxSize(450, 650);
        loginCard.setPadding(new Insets(40));

        loginCard.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.65);" +
                        "-fx-background-radius: 30;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.8);" +
                        "-fx-border-radius: 30;" +
                        "-fx-border-width: 2;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 25, 0, 0, 0);"
        );

        // --- 4. LOGO & TITLE SECTION ---
        ImageView logoView = new ImageView();
        try {
            InputStream logoStream = getClass().getResourceAsStream("/images/logo.png");
            if (logoStream != null) {
                logoView.setImage(new Image(logoStream));
                logoView.setFitWidth(100);
                logoView.setPreserveRatio(true);
                logoView.setSmooth(true);
            }
        } catch (Exception e) {
            System.out.println("Logo not found. Check src/images/logo.png");
        }

        Label title = new Label("CampusCore");
        title.setFont(Font.font("Times New Roman", FontWeight.BOLD, 42));
        title.setTextFill(Color.BLUE);

        Label subTitle = new Label("University Management System");
        subTitle.setTextFill(Color.BLUE);
        subTitle.setFont(Font.font("Times New Roman", 14));

        // --- 5. INPUT FIELDS ---
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        styleInputField(usernameField);

        // --- PASSWORD SECTION WITH EYE BUTTON ---
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        styleInputField(passwordField);

        TextField passwordText = new TextField(); // The visible field
        passwordText.setManaged(false);
        passwordText.setVisible(false);
        styleInputField(passwordText);

        Button showPasswordBtn = new Button("👁");
        showPasswordBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #1a237e; -fx-cursor: hand; -fx-font-size: 18px;");

        StackPane passwordContainer = new StackPane();
        passwordContainer.getChildren().addAll(passwordField, passwordText, showPasswordBtn);
        StackPane.setAlignment(showPasswordBtn, Pos.CENTER_RIGHT);
        StackPane.setMargin(showPasswordBtn, new Insets(0, 10, 0, 0));

        showPasswordBtn.setOnAction(e -> {
            if (passwordField.isVisible()) {
                passwordText.setText(passwordField.getText());
                passwordText.setVisible(true);
                passwordText.setManaged(true);
                passwordField.setVisible(false);
                passwordField.setManaged(false);
                showPasswordBtn.setText("🙈");
            } else {
                passwordField.setText(passwordText.getText());
                passwordField.setVisible(true);
                passwordField.setManaged(true);
                passwordText.setVisible(false);
                passwordText.setManaged(false);
                showPasswordBtn.setText("👁");
            }
        });

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Administrator", "Teacher", "Student");
        roleBox.setPromptText("Select Role");
        roleBox.setMaxWidth(Double.MAX_VALUE);
        roleBox.setPrefHeight(45);
        roleBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #dcdde1; -fx-border-radius: 10;");

        Button loginBtn = new Button("Login");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setPrefHeight(50);
        loginBtn.setCursor(javafx.scene.Cursor.HAND);
        loginBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 10;");

        // --- 6. BUTTON ACTION (UPDATED LOGIC) ---
        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            // Get text from whichever field is currently active
            String pass = passwordField.isVisible() ? passwordField.getText() : passwordText.getText();
            String role = roleBox.getValue();

            if (user.isEmpty() || pass.isEmpty() || role == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Login Error");
                alert.setHeaderText(null);
                alert.setContentText("Please enter username, password, and select a role.");
                alert.show();
            } else {
                Dashboard dashboard = new Dashboard();
                dashboard.start(new Stage(), user, role);
                primaryStage.close();
            }
        });

        // --- 7. ASSEMBLY ---
        VBox.setMargin(logoView, new Insets(0, 0, 10, 0));
        loginCard.getChildren().addAll(logoView, title, subTitle, new Label(), usernameField, passwordContainer, roleBox, loginBtn);

        root.getChildren().addAll(bgImage, overlay, loginCard);

        Scene scene = new Scene(root, 1280, 800);
        primaryStage.setTitle("CampusCore");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void styleInputField(TextField field) {
        field.setPrefHeight(45);
        field.setStyle(
                "-fx-background-color: #FFFFFF;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 0 40 0 15;" + // Increased right padding so text doesn't overlap eye
                        "-fx-text-fill: #2c3e50;" +
                        "-fx-prompt-text-fill: #95a5a6;" +
                        "-fx-border-color: #dcdde1;" +
                        "-fx-border-radius: 10;"
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}