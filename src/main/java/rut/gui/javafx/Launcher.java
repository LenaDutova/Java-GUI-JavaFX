package rut.gui.javafx;

import javafx.application.Application;
import rut.gui.javafx.fxml.FXMLGuiApplication;

public class Launcher {

    private static boolean CODE_OR_FXML = false;

    public static void main(String[] args) {
        if (CODE_OR_FXML) Application.launch(GUIApplication.class, args);
        else Application.launch(FXMLGuiApplication.class, args);
    }
}
