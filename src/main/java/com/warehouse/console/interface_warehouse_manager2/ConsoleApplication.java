package com.warehouse.console.interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Corresponsal;
import com.warehouse.business_logic.objects.Producto;
import com.warehouse.graphic_interface_warehouse_manager2.GestorCorresponsal;

import java.util.HashMap;
import java.util.Scanner;

public class ConsoleApplication {


    static HashMap<String, Producto> productos = new HashMap<>();

    public static Scanner sc = new Scanner(System.in);

    public static void Start(String [] args){
        int opcion = 0;
        System.out.println("========Menu Princpial========");
        System.out.println("1. Gestor de Corresponsales");
        System.out.println("2. Gestor de Productos");
        System.out.println("0. Salir");
        System.out.print("Escriba su respuesta: ");
        opcion = sc.nextInt();
        while(opcion!=(-1)){
            switch (opcion){
                case 1:
                    gestionCorresponsales();
                    break;
                case 2:
                    gestionProductos();
                    break;
                case 0:
                    opcion=(-1);
                    System.out.println("Saliendo de la consola.");
                    System.out.println("=========================================");
                    return;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }

    }

    public static void gestionCorresponsales(){
        int opcion=0;
        while(opcion!=(-1)){
            System.out.println("================GestionCorresponsal==================");
            System.out.println("Menu de gestion de Corresponsal.");
            System.out.println("1. Agregar un corresponal.");
            System.out.println("2. Modificar un corresponsal.");
            System.out.println("3. Listar corresponsales.");
            System.out.println("0. Atras.");
            System.out.print("Escriba su respuesta: ");
            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                    agregarCorresponsal();
                    break;
                case 2:
                    modificarCorresponsal();
                    break;
                case 3:
                    listarCorresponsales();
                    break;
                case 0:
                    System.out.println("Saliendo de la consola.");
                    System.out.println("=============================================");
                    opcion=(-1);
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    return;
            }
        }
    }

    public static void agregarCorresponsal(){
        sc.nextLine();
        System.out.println("==========AgregarCorresponsal==========");
        System.out.println("Escribe el DNI del nuevo corresponsal: ");
        String dni = sc.nextLine();

        if(GestorCorresponsal.corresponsales.containsKey(dni)){
            System.out.println("El corresponsal con DNI "+dni+"ya ha sido agregado anteriormente.");
            return;
        }
        System.out.print("Escribe el nombre del nuevo corresponsal: ");
        String nombre = sc.nextLine();

        System.out.print("Escribe la direccion del nuevo corresponsal: ");
        String direccion = sc.nextLine();

        System.out.print("Escribe el telefono del nuevo corresponsal: ");
        String telefono = sc.nextLine();

        Corresponsal c = new Corresponsal(dni, nombre, direccion, telefono);
        GestorCorresponsal.agregarCorresponsal(c);
        System.out.println("El corresponsal: "+c.toString()+" ha sido agregado corresctamente");
        System.out.println("===================================");
    }

    public static void modificarCorresponsal(){
        sc.nextLine();
        System.out.println("==========ModificarCorresponsal==========");
        System.out.print("Escribe el DNI del corresponsal que quieras modificar: ");
        String dni = sc.nextLine();

        if(!GestorCorresponsal.corresponsales.containsKey(dni)){
            System.out.println("El usuario con DNI "+dni+" no existe.");
            return;
        }

        System.out.print("Escribe el nuevo nombre del corresponsal: ");
        String nombre = sc.nextLine();
        System.out.print("Escribe la nueva direccion del corresponsal: ");
        String direccion = sc.nextLine();
        System.out.print("Escribe el nuevo numero de telefono del corresponsal: ");
        String telefono = sc.nextLine();

        try{
            GestorCorresponsal.corresponsales.get(dni).setNombre(nombre);
            GestorCorresponsal.corresponsales.get(dni).setDireccion(direccion);
            GestorCorresponsal.corresponsales.get(dni).setTelefono(telefono);
            System.out.println("El usuario ha sido modificado exsitosamente: ");
            System.out.println(GestorCorresponsal.corresponsales.get(dni).toString()+"\n" +
                    "Direccion: "+GestorCorresponsal.corresponsales.get(dni).getDireccion()+"\n" +
                    "Telefono: "+GestorCorresponsal.corresponsales.get(dni).getTelefono());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public static void listarCorresponsales(){
        for(String dni : GestorCorresponsal.corresponsales.keySet()){
            System.out.println(GestorCorresponsal.corresponsales.get(dni).toString());
            System.out.println("Direccion: "+GestorCorresponsal.corresponsales.get(dni).getDireccion()+"\n" +
                    "Telefono: "+GestorCorresponsal.corresponsales.get(dni).getTelefono());
        }
    }

    public static void gestionProductos(){
        int opcion=0;
        while(opcion!=(-1)){
            System.out.println("================GestionProductos==================");
            System.out.println("Menu de gestion de Producto.");
            System.out.println("1. Agregar un producto.");
            System.out.println("2. Modificar un producto.");
            System.out.println("3. Listar productos.");
            System.out.println("0. Atras.");
            System.out.print("Escriba su respuesta: ");
            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    modificarProducto();
                    break;
                case 3:
                    listarProductos();
                    break;
                case 0:
                    System.out.println("Saliendo de la consola.");
                    System.out.println("=============================================");
                    opcion=(-1);
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    return;
            }
        }
    }

    public static void agregarProducto(){
        sc.nextLine();
        System.out.println("==========AgregarProducto==========");
        System.out.println("Escribe el codigo del nuevo producto: ");
        String codigo = sc.nextLine();

        if(productos.containsKey(codigo)){
            System.out.println("El producto con codigo "+codigo+" ya ha sido agregado anteriormente.");
            return;
        }
        System.out.print("Escribe el nombre del nuevo producto: ");
        String nombre = sc.nextLine();
        System.out.print("Escribe el peso del nuevo corresponsal: ");
        double peso = sc.nextDouble();
        System.out.print("Escribe el telefono del nuevo corresponsal: ");
        double ancho = sc.nextDouble();
        System.out.print("Escribe la direccion del nuevo corresponsal: ");
        double alto = sc.nextDouble();
        System.out.print("Escribe el telefono del nuevo corresponsal: ");
        double largo = sc.nextDouble();


        Producto p = new Producto(codigo, nombre, peso, ancho, alto, largo);
        productos.put(codigo, p);
        System.out.println("El corresponsal: "+p.toString()+" ha sido agregado corresctamente");
        System.out.println("===================================");
    }

    public static void modificarProducto(){
        sc.nextLine();
        System.out.println("==========ModificarProducto==========");
        System.out.print("Escribe el codigo del producto que quieras modificar: ");
        String codigo = sc.nextLine();

        if(!GestorCorresponsal.corresponsales.containsKey(codigo)){
            System.out.println("El usuario con DNI "+codigo+" no existe.");
            return;
        }

        System.out.print("Escribe el nuevo nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Escribe el nuevo peso del producto: ");
        double peso = sc.nextDouble();
        System.out.print("Escribe el nuevo ancho del producto: ");
        double ancho = sc.nextDouble();
        System.out.print("Escribe el nuevo alto del producto: ");
        double alto = sc.nextDouble();
        System.out.print("Escribe el nuevo largo del producto: ");
        double largo = sc.nextDouble();

        try{
            productos.get(codigo).setNombre(nombre);
            productos.get(codigo).setPeso(peso);
            productos.get(codigo).setAncho(ancho);
            productos.get(codigo).setAlto(alto);
            productos.get(codigo).setLargo(largo);
            System.out.println("El producto ha sido modificado exsitosamente: ");
            System.out.println(productos.get(codigo).toString()+"\n" +
                    "Peso: "+productos.get(codigo).getPeso()+"\n" +
                    "Volumen: "+productos.get(codigo).volumen()+" m3");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public static void listarProductos(){
        for(String codigo : productos.keySet()){
            System.out.println(productos.get(codigo).toString());
            System.out.println("Peso: "+productos.get(codigo).getPeso()+"\n" +
                    "Volumen: "+ productos.get(codigo).volumen()+" m3");
        }
    }

}
