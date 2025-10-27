package com.itza.store.modelo;

import com.itza.store.excepciones.ValidacionException;

/**
 * Clase abstracta que representa un producto de maquillaje.
 * Contiene atributos y metodos comunes a todos los tipos de productos.
 */
public abstract class Producto {

    private String nombre;
    private String marca;
    private double precio;
    private int stock;

    private static int contadorProductos = 0;

    /**
     * Constructor base que incrementa el contador de productos.
     */
    public Producto() {
        contadorProductos++;
    }

    /**
     * Metodo protected que genera un ID interno.
     * Solo visible para las clases hijas.
     * @return ID interno generado
     */
    protected String generarIDInterno() {
        return (marca.substring(0, 2) + nombre.substring(0, 2)).toUpperCase() + "-" + contadorProductos;
    }

    // ------------------ Getters y Setters ------------------

    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre nombre del producto
     * @throws IllegalArgumentException si el nombre es nulo o contiene numeros
     */
    public void setNombre(String nombre) {
        if (nombre == null || !nombre.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("El nombre solo debe contener letras");
        }
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    /**
     * @param marca nombre de la marca
     * @throws IllegalArgumentException si la marca es nula o vacia
     */
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    /**
     * @param precio valor del producto
     * @throws ValidacionException si el precio es menor o igual a cero
     */
    public void setPrecio(double precio) throws ValidacionException {
        if (precio <= 0) {
            throw new ValidacionException("El precio debe ser mayor a cero");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    /**
     * @param stock cantidad disponible
     * @throws ValidacionException si el stock es negativo
     */
    public void setStock(int stock) throws ValidacionException {
        if (stock < 0) {
            throw new ValidacionException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }

    public static int getContadorProductos() {
        return contadorProductos;
    }

    // Metodo abstracto
    public abstract void mostrarInformacion();
}
