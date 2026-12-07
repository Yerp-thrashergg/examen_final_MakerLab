module cl.duoc.makerlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.makerlab to javafx.fxml;
    exports cl.duoc.makerlab;
}