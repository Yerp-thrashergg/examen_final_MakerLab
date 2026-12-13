module cl.duoc.makerlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.makerlab to javafx.fxml;
    opens cl.duoc.makerlab.controller to javafx.fxml;
    opens cl.duoc.makerlab.model to javafx.base;

    exports cl.duoc.makerlab;
    exports cl.duoc.makerlab.controller;
}