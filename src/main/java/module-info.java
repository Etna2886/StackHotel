module com.mycompany.stackhotel {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.stackhotel to javafx.fxml;
    opens com.mycompany.stackhotel.controller to javafx.fxml;
    exports com.mycompany.stackhotel;
}