module org.example.modelviewcontroller {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.example.modelviewcontroller to javafx.fxml;
    exports org.example.modelviewcontroller;
}