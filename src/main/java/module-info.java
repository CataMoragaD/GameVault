module com.example.gamevault {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.gamevault to javafx.fxml;
    opens com.example.gamevault.controller to javafx.fxml;
    opens com.example.gamevault.model to javafx.base;

    exports com.example.gamevault;
    exports com.example.gamevault.controller;
}