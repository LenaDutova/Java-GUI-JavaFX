package rut.gui.javafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GUIApplication extends Application {

    private int count = 0;
    private Label txtCounter;

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("JavaFX GUI from code");
        primaryStage.setWidth(300);
        primaryStage.setHeight(300);

        Button btnCounter = new Button("Click!");
        btnCounter.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                txtCounter.setText(String.valueOf(++count));
            }
        });

        Button btnReset = new Button("Reset");
        btnReset.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                resetCounter();
            }
        });

        this.txtCounter = new Label(String.valueOf(count));
        this.txtCounter.setFont(new Font(72.0));
        this.txtCounter.setOnMouseClicked(mouseEvent -> changeCounterColor());

        BorderPane pane = new BorderPane(txtCounter); // center
        FlowPane buttons = new FlowPane();
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(btnReset, btnCounter);
        pane.setBottom(buttons);

        Scene scene = new Scene(pane);// заполонит

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void resetCounter(){
        i = 0;
        this.count = 0;
        this.txtCounter.setText(String.valueOf(0));
        this.txtCounter.setTextFill(Color.BLACK);
    }

    public void changeCounterColor(){
        // смена цвета текста
        this.txtCounter.setTextFill(colors[i++ % colors.length]);
    }

    private static int i = 0;
    private static Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.MAGENTA};
}