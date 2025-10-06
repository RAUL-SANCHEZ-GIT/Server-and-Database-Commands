module org.example.modelviewcontroller {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.httpcomponents.httpclient;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires com.fasterxml.jackson.databind;
    requires org.apache.httpcomponents.httpcore;
    requires java.sql;

    opens org.example.modelviewcontroller to javafx.fxml;
    exports org.example.modelviewcontroller;
    opens org.example.modelviewcontroller.model to com.fasterxml.jackson.databind;

}