module com.mycompany.foodmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;

    opens com.mycompany.foodmanagement to javafx.fxml;
    exports com.mycompany.foodmanagement;
}
