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

public class ModificarCorresponsales extends Application {
    static boolean encontrado = false;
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
        Label labelMensaje = new Label();
        gridPane.add(labelMensaje, 2,1);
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


        Button btnModificar = new Button("Modificar");
        btnModificar.setDisable(true);
        Button btnBuscar = new Button("Buscar");

/// //////////////////////////////////////////////////////////////////////////////////////////////
        btnBuscar.setOnMouseClicked((e)->{

            String id = textFieldIDCorresponsal.getText();

            if(!GestorCorresponsal.corresponsales.containsKey(id)){
                labelMensaje.setText("No encontrado");
                textFieldIDCorresponsal.setText("");
                textFieldNombre.setText("");
                textFieldDireccion.setText("");
                textFieldTelefono.setText("");
                btnModificar.setDisable(true);
                labelVerificacion.setText("");

            } else{
                labelMensaje.setText("");
                Corresponsal c = GestorCorresponsal.corresponsales.get(id);

                textFieldNombre.setText(c.getNombre());
                textFieldDireccion.setText(c.getDireccion());
                textFieldTelefono.setText(c.getTelefono());

                btnModificar.setDisable(false);

                btnModificar.setOnMouseClicked((evento)->{

                    String name = textFieldNombre.getText();
                    String direction = textFieldDireccion.getText();
                    String phone = textFieldTelefono.getText();

                    GestorCorresponsal.corresponsales.get(id).setNombre(name);
                    GestorCorresponsal.corresponsales.get(id).setDireccion(direction);
                    GestorCorresponsal.corresponsales.get(id).setTelefono(phone);

                    labelVerificacion.setText("Modificado");

                });

            }

        });
        gridPane.add(btnBuscar, 2,4);
        GridPane.setMargin(btnBuscar, new Insets(0, 10, 0, 20));//(arriba, derecha, abajo, izquierda)
        gridPane.add(btnModificar, 3,4);
        GridPane.setMargin(btnModificar, new Insets(0, 10, 0, 10));//(arriba, derecha, abajo, izquierda)

/// /////////////////////////////////////////////////////////////////////////////////////////////



        Scene scene = new Scene(gridPane, 400, 240);
        stage.setTitle("Modificar Corresponsales");
        stage.setScene(scene);
        stage.show();
    }
}
