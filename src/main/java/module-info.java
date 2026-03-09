module rut.gui.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens rut.gui.javafx to javafx.fxml;
    exports rut.gui.javafx;
    exports rut.gui.javafx.fxml;
    opens rut.gui.javafx.fxml to javafx.fxml;
}