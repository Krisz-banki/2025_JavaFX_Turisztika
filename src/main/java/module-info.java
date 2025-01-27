module com.example.latogatokozpont {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens com.example.latogatokozpont to javafx.fxml;
    exports com.example.latogatokozpont;
}