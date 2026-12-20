package app;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    @Override public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/calculator.fxml"));
        Scene scene = new Scene(root, 320, 480);
        stage.setTitle("Калькулятор");
        stage.setMinWidth(280); stage.setMinHeight(420);
        stage.setScene(scene); stage.show();
    }
}