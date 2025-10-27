package com.itza.store.main;
import com.itza.store.modelo.*;
import com.itza.store.excepciones.ValidacionException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal del sistema ItzaStore.
 * Permite registrar y visualizar productos de maquillaje.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENU ITZASTORE MAKEUP =====");
            System.out.println("1. Registrar Base");
            System.out.println("2. Registrar Labial");
            System.out.println("3. Ver cantidad de productos creados");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");

            int opcion;
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes ingresar un numero valido.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {
                case 1 -> registrarBase(sc);
                case 2 -> registrarLabial(sc);
                case 3 -> System.out.println("Productos creados: " + Producto.getContadorProductos());
                case 4 -> salir = true;
                default -> System.out.println("Opcion no valida.");
            }
        }

        System.out.println("Gracias por usar ItzaStore Makeup.");
    }

    private static void registrarBase(Scanner sc) {
        Base base = new Base();
        try {
            System.out.print("Marca: ");
            base.setMarca(sc.nextLine());

            System.out.print("Nombre: ");
            base.setNombre(sc.nextLine());

            System.out.print("Tono: ");
            base.setTono(sc.nextLine());

            System.out.print("Precio: ");
            base.setPrecio(sc.nextDouble());

            System.out.print("Stock: ");
            base.setStock(sc.nextInt());

            base.mostrarInformacion();

        } catch (ValidacionException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: tipo de dato incorrecto.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static void registrarLabial(Scanner sc) {
        Labial labial = new Labial();
        try {
            System.out.print("Marca: ");
            labial.setMarca(sc.nextLine());

            System.out.print("Nombre: ");
            labial.setNombre(sc.nextLine());

            System.out.print("Acabado (mate, brillante, cremoso): ");
            labial.setAcabado(sc.nextLine());

            System.out.print("Precio: ");
            labial.setPrecio(sc.nextDouble());

            System.out.print("Stock: ");
            labial.setStock(sc.nextInt());

            labial.mostrarInformacion();

        } catch (ValidacionException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: tipo de dato incorrecto.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
