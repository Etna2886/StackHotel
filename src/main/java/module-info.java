module com.mycompany.stackhotel {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.stackhotel to javafx.fxml;
    exports com.mycompany.stackhotel;
}
