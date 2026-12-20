package app;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ShapesApp extends Application {
    @Override public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/shapes.fxml"));
        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("Геометрические фигуры");
        stage.setMinWidth(600); stage.setMinHeight(400);
        stage.setScene(scene); stage.show();
    }
}