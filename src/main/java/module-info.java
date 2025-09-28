module com.example.hyperlinkhmef {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.hyperlinkhmef to javafx.fxml;
    exports com.example.hyperlinkhmef;
}