module nsubba.project.calculator {
    requires javafx.controls;
    requires javafx.fxml;
    requires exp4j;


    opens nsubba.project.calculator to javafx.fxml;
    exports nsubba.project.calculator;
}