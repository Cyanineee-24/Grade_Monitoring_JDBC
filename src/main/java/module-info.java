module com.example.grade_monitoring_final {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;


    opens com.example.grade_monitoring_final to javafx.fxml;
    exports com.example.grade_monitoring_final;
}