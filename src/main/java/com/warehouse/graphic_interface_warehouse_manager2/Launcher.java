package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.console.interface_warehouse_manager2.ConsoleApplication;
import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {

        ConsoleApplication.Start(new String[]{});

        if (args.length > 0){
            if (args[0].equalsIgnoreCase("-gui")){
                Application.launch(GraphicApplication.class, args);
            } else if (args[0].equalsIgnoreCase("-nogui")){
                ConsoleApplication.Start(args);
            }
        }

    }
}
