module com.duoc.barrio_sneakers {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;

    opens com.duoc.barrio_sneakers to javafx.fxml;
    exports com.duoc.barrio_sneakers;
}