package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Corresponsal;
import com.warehouse.business_logic.objects.Producto;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.charset.CoderResult;

public class AgregarProductos extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));

        Label labelTitulo = new Label("Agregar Producto ");
        gridPane.add(labelTitulo, 1,0);
        GridPane.setMargin(labelTitulo, new Insets(0, 0, 10, 0));//(arriba, derecha, abajo, izquierda)

        Label labelCodProducto = new Label("Id: ");
        gridPane.add(labelCodProducto, 0,1);
        Label labelNombreProducto = new Label("Nombre: ");
        gridPane.add(labelNombreProducto, 0,2);
        Label labelPeso = new Label("Direccion: ");
        gridPane.add(labelPeso, 0,3);
        Label labelAncho = new Label("Telefono: ");
        gridPane.add(labelAncho, 0,4);
        Label labelAlto = new Label("Alto: ");
        gridPane.add(labelAlto, 0,5);
        Label labelLargo = new Label("Largo: ");
        gridPane.add(labelLargo, 0,6);
        Label labelVerificacion = new Label("");
        gridPane.add(labelVerificacion, 1,7);

        TextField textFieldCodProducto = new TextField();
        gridPane.add(textFieldCodProducto, 1,1);
        TextField textFieldNombre = new TextField();
        gridPane.add(textFieldNombre, 1,2);
        TextField textFieldPeso = new TextField();
        gridPane.add(textFieldPeso, 1,3);
        TextField textFieldAncho = new TextField();
        gridPane.add(textFieldAncho, 1,4);
        TextField textFieldAlto = new TextField();
        gridPane.add(textFieldAlto, 1,5);
        TextField textFieldLargo = new TextField();
        gridPane.add(textFieldLargo, 1,6);

        Button btnGuardar = new Button("Guardar");
        btnGuardar.setOnMouseClicked((evento)->{
            String cod = textFieldCodProducto.getText();
            String name = textFieldNombre.getText();
            double peso = Double.parseDouble(textFieldPeso.getText());
            double ancho = Double.parseDouble(textFieldAncho.getText());
            double alto = Double.parseDouble(textFieldAlto.getText());
            double largo = Double.parseDouble(textFieldLargo.getText());

            Producto p = new Producto(cod, name, peso, ancho, alto, largo);

            GestorProducto.productos.put(cod, p);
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


        Scene scene = new Scene(gridPane, 425, 240);
        stage.setTitle("Agregar Corresponsales");
        stage.setScene(scene);
        stage.show();

    }
}
