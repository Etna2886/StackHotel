module com.mycompany.stackhotel {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;

    opens com.mycompany.stackhotel to javafx.fxml;
    opens com.mycompany.stackhotel.controller to javafx.fxml;
    opens com.mycompany.stackhotel.model to org.hibernate.orm.core, javafx.base;

    exports com.mycompany.stackhotel;
}