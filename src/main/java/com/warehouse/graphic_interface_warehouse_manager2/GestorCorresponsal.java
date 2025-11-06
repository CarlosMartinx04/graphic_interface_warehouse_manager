package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Corresponsal;

import java.util.HashMap;

public class GestorCorresponsal {
    static HashMap <String, Corresponsal> corresponsales = new HashMap<>();

    public static void agregarCorresponsal(Corresponsal corresponsal){
        corresponsales.put(corresponsal.getId(), corresponsal);
    }

}
