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

public class CampusMapView {

    // Static to keep the map loaded when switching tabs within CampusCore
    private static Image uploadedMap = null;
    private ImageView mapImageView;

    public StackPane getView() {
        StackPane root = new StackPane();

        // --- 1. BLURRED BACKGROUND LAYER ---
        Region bgRegion = new Region();
        try {
            InputStream is = getClass().getResourceAsStream("/images/map.png");
            if (is != null) {
                Image bgImg = new Image(is);
                BackgroundImage bImg = new BackgroundImage(bgImg,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));

                bgRegion.setBackground(new Background(bImg));
            }
        } catch (Exception e) {
            bgRegion.setStyle("-fx-background-color: #f5f6fa;");
        }

        // --- 2. MAIN CONTENT ---
        VBox layout = new VBox(25);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: transparent;");

        // Title
        Label title = new Label("University Campus Map");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: WHITE;");

        // Control Buttons
        HBox controls = new HBox(15);
        controls.setAlignment(Pos.CENTER);

        Button uploadBtn = new Button("Upload Map Image");
        uploadBtn.setCursor(javafx.scene.Cursor.HAND);
        uploadBtn.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;");

        Button removeBtn = new Button("Remove Map");
        removeBtn.setCursor(javafx.scene.Cursor.HAND);
        removeBtn.setStyle("-fx-background-color: #eb4d4b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;");

        controls.getChildren().addAll(uploadBtn, removeBtn);

        // Image Display (No Canvas/Box)
        mapImageView = new ImageView();
        mapImageView.setFitWidth(1000); // Matching your ScheduleView width
        mapImageView.setPreserveRatio(true);
        mapImageView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 5);");

        if (uploadedMap != null) {
            mapImageView.setImage(uploadedMap);
        }

        // Actions
        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Map Image");
            File selectedFile = fileChooser.showOpenDialog(null);
            if (selectedFile != null) {
                uploadedMap = new Image(selectedFile.toURI().toString());
                mapImageView.setImage(uploadedMap);
            }
        });

        removeBtn.setOnAction(e -> {
            uploadedMap = null;
            mapImageView.setImage(null);
        });

        layout.getChildren().addAll(title, controls, mapImageView);

        // --- 3. SCROLL LOGIC ---
        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        // Final Stack
        root.getChildren().addAll(bgRegion, scrollPane);

        return root;
    }
}