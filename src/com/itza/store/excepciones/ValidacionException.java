package com.itza.store.excepciones;
/**
 * Excepcion personalizada para validar datos del sistema de maquillaje.
 */
public class ValidacionException extends Exception {
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
