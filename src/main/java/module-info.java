module com.example.agrilink {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;

    opens com.example.agrilink to javafx.fxml;
    exports com.example.agrilink;

    opens com.example.agrilink.controller to javafx.fxml;
    exports com.example.agrilink.controller;

    opens com.example.agrilink.models to javafx.base;
    exports com.example.agrilink.models;

}