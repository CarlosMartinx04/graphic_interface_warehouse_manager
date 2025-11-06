package com.warehouse.graphic_interface_warehouse_manager2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ModificarCorresponsales extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));

        Label labelTitulo = new Label("Modificar Corresponsal ");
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

        TextField textFieldIDCorresponsal = new TextField();
        gridPane.add(textFieldIDCorresponsal, 1,1);
        TextField textFieldNombre = new TextField();
        gridPane.add(textFieldNombre, 1,2);
        TextField textFieldDireccion = new TextField();
        gridPane.add(textFieldDireccion, 1,3);
        TextField textFieldTelefono = new TextField();
        gridPane.add(textFieldTelefono, 1,4);

        Button btnModificar = new Button("Guardar");
        btnModificar.setOnMouseClicked((evento)->{

            String id = textFieldIDCorresponsal.getText();
            String name = textFieldNombre.getText();
            String direction = textFieldDireccion.getText();
            String phone = textFieldTelefono.getText();

            if(!GestorCorresponsal.corresponsales.containsKey(id)){

            } else{
                GestorCorresponsal.corresponsales.get(id).setNombre(name);
                GestorCorresponsal.corresponsales.get(id).setDireccion(direction);
                GestorCorresponsal.corresponsales.get(id).setTelefono(phone);
            }

        });
        gridPane.add(btnModificar, 3,4);

        Scene scene = new Scene(gridPane, 400, 240);
        stage.setTitle("Modificar Corresponsales");
        stage.setScene(scene);
        stage.show();
    }
}
