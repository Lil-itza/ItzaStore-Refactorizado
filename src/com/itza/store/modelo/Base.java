package com.itza.store.modelo;
/**
 * Clase que representa una base de maquillaje.
 */
public class Base extends Producto {

    private String tono;

    public String getTono() {
        return tono;
    }

    public void setTono(String tono) {
        if (tono == null || tono.trim().isEmpty()) {
            throw new IllegalArgumentException("El tono no puede estar vacio");
        }
        this.tono = tono;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nProducto: Base de maquillaje");
        System.out.println("Marca: " + getMarca());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Tono: " + tono);
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Stock disponible: " + getStock());
        System.out.println("ID interno: " + generarIDInterno());
    }
}
