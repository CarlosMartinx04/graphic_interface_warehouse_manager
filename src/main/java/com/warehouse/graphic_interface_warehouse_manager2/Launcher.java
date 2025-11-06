package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.console.interface_warehouse_manager2.ConsoleApplication;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher {
    public static void main(String[] args) {
//ESTO LO COGI DE CHATGPT PORQUE NO TENIA NI IDEA DE COMO HACERLO
//        ConsoleApplication.Start(new String[]{});
        Thread consolaThread = new Thread(() -> {
            ConsoleApplication.Start(new String[]{});
        });
        consolaThread.setDaemon(true); // no bloquea cierre del programa
        consolaThread.start();

        // Iniciar interfaz JavaFX (en otro hilo)
        javafx.application.Application.launch(AgregarCorresponsal.class);
    }

//        if (args.length > 0){
//            if (args[0].equalsIgnoreCase("-gui")){
//                Application.launch(GraphicApplication.class, args);
//            } else if (args[0].equalsIgnoreCase("-nogui")){
//                ConsoleApplication.Start(args);
//            }
//        }


}
