package rut.gui.javafx.fxml;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class CounterController {
    @FXML
    private Label counterText;
    private int count = 0;

    @FXML
    protected void onCounterButtonClick() {
        counterText.setText(String.valueOf(++count));
    }

    @FXML
    protected void onResetButtonClick() {
        this.count = 0;
        counterText.setText(String.valueOf(0));
        counterText.setTextFill(Color.BLACK);
    }

    @FXML
    protected void onCounterClicked() {
        counterText.setTextFill(Color.GREEN);
    }
}
