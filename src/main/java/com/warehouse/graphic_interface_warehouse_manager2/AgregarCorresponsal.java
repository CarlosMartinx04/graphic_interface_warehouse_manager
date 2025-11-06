package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Corresponsal;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.CompletionException;

public class AgregarCorresponsal extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));

        Label labelTitulo = new Label("Agregar Corresponsal ");
        gridPane.add(labelTitulo, 1,0);
        GridPane.setMargin(labelTitulo, new Insets(0, 0, 10, 0));//(arriba, derecha, abajo, izquierda)

        Label labelIDCorresponsal = new Label("Id: ");
        gridPane.add(labelIDCorresponsal, 0,1);
        Label labelNombreCorresponsal = new Label("Nombre: ");
        gridPane.add(labelNombreCorresponsal, 0,2);
        Label labelDireccion = new Label("Direccion: ");
        gridPane.add(labelDireccion, 0,3);
        Label labelTelefono = new Label("Telefono: ");
        gridPane.add(labelTelefono, 0,4);
        Label labelVerificacion = new Label("");
        gridPane.add(labelVerificacion, 1,5);

        TextField textFieldIDCorresponsal = new TextField();
        gridPane.add(textFieldIDCorresponsal, 1,1);
        TextField textFieldNombre = new TextField();
        gridPane.add(textFieldNombre, 1,2);
        TextField textFieldDireccion = new TextField();
        gridPane.add(textFieldDireccion, 1,3);
        TextField textFieldTelefono = new TextField();
        gridPane.add(textFieldTelefono, 1,4);

        Button btnGuardar = new Button("Guardar");
        btnGuardar.setOnMouseClicked((evento)->{
            String id = textFieldIDCorresponsal.getText();
            String name = textFieldNombre.getText();
            String direction = textFieldDireccion.getText();
            String phone = textFieldTelefono.getText();

            Corresponsal c = new Corresponsal(id, name, direction, phone);

            GestorCorresponsal.agregarCorresponsal(c);
            labelVerificacion.setText("Agregado Correctamente");

        });
        gridPane.add(btnGuardar, 3,4);
        GridPane.setMargin(btnGuardar, new Insets(0, 10, 0, 10));//(arriba, derecha, abajo, izquierda)


        Button btnModificar = new Button("Modificar");
        btnModificar.setOnMouseClicked((event)->{
            ModificarCorresponsales modificar = new ModificarCorresponsales();
            try {
                modificar.start(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        gridPane.add(btnModificar,2,4);
        GridPane.setMargin(btnModificar, new Insets(0, 10, 0, 20));//(arriba, derecha, abajo, izquierda)


        Scene scene = new Scene(gridPane, 400, 240);
        stage.setTitle("Agregar Corresponsales");
        stage.setScene(scene);
        stage.show();

    }

}
