package nsubba.project.calculator;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Calculator extends GridPane {
    private final String[][] NUMBER_PAD = {
            {"C", "+/-", "%", "/"},
            {"7", "8", "9", "X"},
            {"4", "5", "6", "-"},
            {"1", "2", "3", "+"},
            {"0", null, ".", "="}
    };
    private final Button[][] cellsPad = new Button[5][4];
    private Button window;

    public Calculator() {
        setHgap(10);
        setVgap(10);
        setAlignment(Pos.CENTER);

        init();
    }

    public void setDisplay(Button window) {
        this.window = window;
    }

    private void init() {
        for (int r = 0; r < NUMBER_PAD.length; r++) {
            for (int c = 0; c < NUMBER_PAD[r].length; c++) {
                if (NUMBER_PAD[r][c] == null) {
                    continue;
                }

                Button button = new Button();
                button.getStyleClass().add("button");
                button.setPrefSize(100, 100);
                button.setText(NUMBER_PAD[r][c]);
                cellsPad[r][c] = button;

                button.setOnAction(e -> {
                    handleButton(button.getText());

                });

                if (NUMBER_PAD[r][c].equals("0")) {
                    button.setPrefSize(200 + getHgap(), 100);
                    // button, colIndex, rowIndex, colSpan, rowSpan
                    add(button, c, r, 2, 1);
                } else {
                    add(button, c, r);
                }
            }
        }
    }

    private void handleButton(String val) {
        if (window == null) return;

        switch (val) {
            case "C":
                window.setText("");
                break;
            case "=":
                evaluateExpression();
                break;
            default:
                window.setText(window.getText() + val);
        }
    }

    private void evaluateExpression() {
        try {
            String expr = window.getText();

            expr = expr.replace("X", "*");

            Expression expression = new ExpressionBuilder(expr).build();
            double result = expression.evaluate();

            window.setText(String.valueOf(result));
        } catch (Exception e) {
            window.setText("Error");
        }
    }
}
