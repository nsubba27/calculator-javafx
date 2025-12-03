package nsubba.project.calculator;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Calculator calculator = new Calculator();

        Button window = new Button("");
        window.setAlignment(Pos.BOTTOM_RIGHT);
        window.setPrefSize(430, 200);
        window.setFocusTraversable(false);
        window.setMouseTransparent(true);
        window.getStyleClass().add("window");
        calculator.setDisplay(window);

        VBox root = new VBox(
                10,
                window,
                calculator
        );

        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("root");

        Scene scene = new Scene(root);

        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(("styles.css"))).toExternalForm());

        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();


    }
}
