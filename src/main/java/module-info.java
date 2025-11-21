module com.example.studentinfo {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires java.sql;
    requires java.desktop;

    opens com.example.studentinfo to javafx.fxml, com.google.gson;
    opens com.example.studentinfo.model to javafx.fxml, com.google.gson;

    exports com.example.studentinfo;
}
