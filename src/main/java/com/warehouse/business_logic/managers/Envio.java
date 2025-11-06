package com.warehouse.business_logic.managers;

import com.warehouse.business_logic.objects.Corresponsal;
import com.warehouse.business_logic.objects.Producto;

import java.time.LocalDate;

public class Envio {
    private Producto producto;
    private Corresponsal remitente;
    private Corresponsal destinatario;
    private LocalDate fechaEnvio;
    private LocalDate fechaSalida;

    public Envio(Producto producto, Corresponsal remitente, Corresponsal destinatario, LocalDate fechaEnvio) {
        this.producto = producto;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.fechaEnvio = fechaEnvio;
    }

    public void registrarSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public long diasEnAlmacen() {
        if (fechaSalida == null) return 0;
        return java.time.temporal.ChronoUnit.DAYS.between(fechaEnvio, fechaSalida);
    }

    @Override
    public String toString() {
        return "Envío de " + producto +
                " | Remitente: " + remitente +
                " | Destinatario: " + destinatario +
                " | Fecha envío: " + fechaEnvio +
                (fechaSalida != null ? " | Fecha salida: " + fechaSalida : " | En almacén actualmente");
    }
}
