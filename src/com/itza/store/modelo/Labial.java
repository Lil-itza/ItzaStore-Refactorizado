package com.itza.store.modelo;

/**
 * Clase que representa un labial.
 */
public class Labial extends Producto {

    private String acabado; // mate, brillante, cremoso

    public String getAcabado() {
        return acabado;
    }

    public void setAcabado(String acabado) {
        if (acabado == null || acabado.trim().isEmpty()) {
            throw new IllegalArgumentException("El acabado no puede estar vacio");
        }
        this.acabado = acabado;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nProducto: Labial");
        System.out.println("Marca: " + getMarca());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Acabado: " + acabado);
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Stock disponible: " + getStock());
        System.out.println("ID interno: " + generarIDInterno());
    }
}
