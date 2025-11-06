package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.console.interface_warehouse_manager2.ConsoleApplication;
import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        // Iniciar hilo para la interfaz por consola
        Thread consolaThread = new Thread(() -> {
            ConsoleApplication.
        });
        consolaThread.setDaemon(true); // no bloquea cierre del programa
        consolaThread.start();

        // Iniciar interfaz JavaFX (en otro hilo)
        javafx.application.Application.launch(JavaFXApp.class);
    }


}
