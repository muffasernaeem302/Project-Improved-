import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.InputStream;

public class ScheduleView {

    // Persistent storage for the image across sessions
    private static Image savedImage = null;
    private ImageView scheduleImageView;

    public StackPane getView() {
        StackPane root = new StackPane();

        // --- 1. BLURRED BACKGROUND LAYER ---
        Region bgRegion = new Region();
        try {
            // Loading from src/images/timetable.png
            InputStream is = getClass().getResourceAsStream("/images/timetable.png");
            if (is != null) {
                Image bgImg = new Image(is);
                BackgroundImage bImg = new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));

                bgRegion.setBackground(new Background(bImg));
            } else {
                bgRegion.setStyle("-fx-background-color: #f5f6fa;");
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        // Semitransparent overlay to make the UI elements pop
        Region overlay = new Region();
        overlay.setStyle("-fx-background-color: rgba(255, 255, 255, 0.1);");

        // --- 2. MAIN CONTENT ---
        VBox layout = new VBox(25);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.TOP_CENTER);
        // Removed hardcoded background color to see the blur through it
        layout.setStyle("-fx-background-color: transparent;");

        // --- Title ---
        Label title = new Label("Academic Schedule");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: WHITE;");

        // --- Control Buttons (HBox) ---
        HBox controls = new HBox(15);
        controls.setAlignment(Pos.CENTER);

        // 1. Upload Button
        Button uploadBtn = new Button("Upload New Schedule");
        uploadBtn.setCursor(javafx.scene.Cursor.HAND);
        uploadBtn.setStyle(
                "-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;"
        );

        // 2. Delete Button
        Button deleteBtn = new Button("Remove Schedule");
        deleteBtn.setCursor(javafx.scene.Cursor.HAND);
        deleteBtn.setStyle(
                "-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;"
        );

        // --- Actions ---
        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Image");
            File selectedFile = fileChooser.showOpenDialog(null);
            if (selectedFile != null) {
                savedImage = new Image(selectedFile.toURI().toString());
                scheduleImageView.setImage(savedImage);
            }
        });

        deleteBtn.setOnAction(e -> {
            savedImage = null;
            scheduleImageView.setImage(null);
        });

        controls.getChildren().addAll(uploadBtn, deleteBtn);

        // --- Image Display ---
        scheduleImageView = new ImageView();
        scheduleImageView.setFitWidth(1000);
        scheduleImageView.setPreserveRatio(true);
        // Added a slight white background to the image container to keep it readable against blur
        scheduleImageView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 5);");

        if (savedImage != null) {
            scheduleImageView.setImage(savedImage);
        }

        layout.getChildren().addAll(title, controls, scheduleImageView);

        // --- 3. SCROLL LOGIC ---
        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        // --- 4. FINAL STACKING ---
        root.getChildren().addAll(bgRegion, overlay, scrollPane);

        return root;
    }
}