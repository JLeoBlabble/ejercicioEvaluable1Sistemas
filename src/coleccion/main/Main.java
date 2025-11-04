package coleccion.main;

// Importar clases necesarias
import coleccion.clases.*;
import coleccion.clases.enums.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Objetos principales
        Scanner scanner = new Scanner(System.in);
        Coleccion miColeccion = new Coleccion();
        int opcion = -1;

        System.out.println("Bienvenido a tu Gestor de Colección");

        // Bucle do-while para el menú
        do {
            mostrarMenu();
            try {
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        anadirNuevaMoneda(scanner, miColeccion);
                        break;
                    case 2:
                        anadirNuevoSello(scanner, miColeccion);
                        break;
                    case 3:
                        miColeccion.mostrarMonedas();
                        break;
                    case 4:
                        miColeccion.mostrarSellos();
                        break;
                    case 5:
                        System.out.println(">>> Precio total de la colección: " +
                                miColeccion.obtenerPrecioTotal() + "€");
                        break;
                    case 6:
                        System.out.println(">>> Rareza media de la colección: " +
                                String.format("%.2f", miColeccion.obtenerRarezaMedia()));
                        break;
                    case 0:
                        System.out.println("¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.err.println("Error: Debes introducir un número válido.");
                scanner.nextLine(); // Limpiar buffer en caso de error
                opcion = -1; // Resetear opción para que el bucle continúe
            }

            if (opcion != 0) {
                System.out.println("\n(Pulsa ENTER para continuar...)");
                scanner.nextLine();
            }

        } while (opcion != 0);

        scanner.close();
    }

    // Metodo estático para mostrar el menú
    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Añadir una nueva moneda");
        System.out.println("2. Añadir un nuevo sello");
        System.out.println("3. Mostrar todas las monedas");
        System.out.println("4. Mostrar todos los sellos");
        System.out.println("5. Mostrar el precio total de la colección");
        System.out.println("6. Mostrar la rareza media de la colección");
        System.out.println("0. Salir");
    }

    // Metodo para añadir Moneda
    private static void anadirNuevaMoneda(Scanner scanner, Coleccion coleccion) {
        try {
            System.out.println("--- Añadir Nueva Moneda ---");
            // Pedir datos
            System.out.print("País: ");
            String pais = scanner.nextLine();

            System.out.print("Autoridad Gobernante: ");
            String autoridad = scanner.nextLine();

            System.out.print("Año (annus): ");
            int annus = scanner.nextInt();

            System.out.print("Valor facial: ");
            double valor = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            System.out.print("Unidad Monetaria: ");
            String unidad = scanner.nextLine();

            System.out.print("Rareza (1-100): ");
            int rareza = scanner.nextInt(); // Aquí puede saltar la excepción

            System.out.print("Precio (€): ");
            double precio = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            // Pedir datos de Moneda
            System.out.print("Composición (ej: Cobre, Plata): ");
            String composicion = scanner.nextLine();

            System.out.print("Peso (g): ");
            double peso = scanner.nextDouble();

            System.out.print("Diámetro (mm): ");
            double diametro = scanner.nextDouble();

            System.out.print("Grosor (mm): ");
            double grosor = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            System.out.print("Estado de Conservación (G, VG, F, VF, XF, AU, UNC): ");
            String estadoStr = scanner.nextLine().toUpperCase();
            EstadoConservacionMoneda estado = EstadoConservacionMoneda.valueOf(estadoStr);

            // Crear el objeto
            Moneda nuevaMoneda = new Moneda(pais, autoridad, annus, valor, unidad, rareza, precio,
                    composicion, peso, diametro, grosor, estado);

            coleccion.anadirMoneda(nuevaMoneda);
            System.out.println("¡Moneda añadida con éxito!");

        } catch (IllegalArgumentException e) {
            // Excepción de la rareza o del Enum
            System.err.println("Error al crear la moneda: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Error: Tipo de dato introducido incorrecto.");
            scanner.nextLine(); // Limpiar buffer
        }
    }

    //Metodo para añadir sello
    private static void anadirNuevoSello(Scanner scanner, Coleccion coleccion) {
        try {
            System.out.println("--- Añadir Nuevo Sello ---");

            // Pedir datos
            System.out.print("País: ");
            String pais = scanner.nextLine();

            System.out.print("Autoridad Gobernante: ");
            String autoridad = scanner.nextLine();

            System.out.print("Año (annus): ");
            int annus = scanner.nextInt();

            System.out.print("Valor facial: ");
            double valor = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            System.out.print("Unidad Monetaria: ");
            String unidad = scanner.nextLine();

            System.out.print("Rareza (1-100): ");
            int rareza = scanner.nextInt(); // Aquí puede saltar la excepción

            System.out.print("Precio (€): ");
            double precio = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            // Pedir datos de Sello
            System.out.print("Altura (mm): ");
            double altura = scanner.nextDouble();

            System.out.print("Anchura (mm): ");
            double anchura = scanner.nextDouble();

            scanner.nextLine(); // Limpiar buffer

            System.out.print("Descripción de la imagen: ");
            String imagen = scanner.nextLine();

            System.out.print("Estado de Conservación (U, NSG, NF, N): ");

            String estadoStr = scanner.nextLine().toUpperCase();
            EstadoConservacionSello estado = EstadoConservacionSello.valueOf(estadoStr);

            // Crear el objeto
            Sello nuevoSello = new Sello(pais, autoridad, annus, valor, unidad, rareza, precio,
                    altura, anchura, imagen, estado);

            coleccion.anadirSello(nuevoSello);
            System.out.println("¡Sello añadido con éxito!");

        } catch (IllegalArgumentException e) {
            System.err.println("Error al crear el sello: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Error: Tipo de dato introducido incorrecto.");
            scanner.nextLine(); // Limpiar buffer
        }
    }
}