module org.example.lab5app {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;

    opens org.example.lab5app to javafx.fxml;
    exports org.example.lab5app;
}