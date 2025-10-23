module com.warehouse.graphic_interface_warehouse_manager2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;

    opens com.warehouse.graphic_interface_warehouse_manager2 to javafx.fxml;
    exports com.warehouse.graphic_interface_warehouse_manager2;
}