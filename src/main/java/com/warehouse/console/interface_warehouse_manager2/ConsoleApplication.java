package com.warehouse.console.interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Corresponsal;

import java.util.HashMap;
import java.util.Scanner;

public class ConsoleApplication {

    static HashMap<String, Corresponsal> corresponsales = new HashMap<>();

    public static void Start(String [] args){
        Scanner sc = new Scanner(System.in);
        int opcion=0;
        while(opcion!=(-1)){
            System.out.println("Menu por Consola.");
            System.out.println("1. Agregar un corresponal.");
            System.out.println("2. Modificar un corresponsal.");
            System.out.println("0. Salir.");
            System.out.print("Escriba su respuesta: ");
            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                    agregarCorresponsal();
                    break;
                case 2:
                    break;
                case 0:
                    System.out.println("Saliendo de la consola.");
                    opcion=(-1);
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    return;
            }
        }
    }

    public static void agregarCorresponsal(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe el DNI del nuevo corresponsal: ");
        String dni = sc.nextLine();

        if(corresponsales.containsKey(dni)){
            System.out.println("El corresponsal con DNI "+dni+"ya ha sido agregado anteriormente.");
            return;
        }
        sc.nextLine();
        System.out.println("Escribe el nombre del nuevo corresponsal: ");
        String nombre = sc.nextLine();

        System.out.println("Escribe la direccion del nuevo corresponsal: ");
        String direccion = sc.nextLine();

        System.out.println("Escribe el telefono del nuevo corresponsal: ");
        String telefono = sc.nextLine();

        Corresponsal c = new Corresponsal(dni, nombre, direccion, telefono);
        corresponsales.put(dni, c);
        System.out.println("El corresponsal: "+c.toString()+" ha sido agregado corresctamente");

    }

}
