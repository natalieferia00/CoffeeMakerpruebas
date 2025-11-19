package edu.ncsu.csc226;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static CoffeeMaker cm;
    private static Scanner scanner;

    public static void main(String[] args) {

        cm = new CoffeeMaker();
        scanner = new Scanner(System.in);
        int opcion = 0;

        // Inicializar con algo de inventario para empezar
        cm.addInventory("10", "10", "10", "10");

        System.out.println("---  Sistema CoffeeMaker Iniciado (Consola)  ---");

        // Bucle principal del menú
        do {
            try {
                mostrarMenuPrincipal();
                opcion = scanner.nextInt();

                switch (opcion) {
                    case 1: // Añadir Receta
                        menuAnadirReceta();
                        break;
                    case 2: // Eliminar Receta
                        menuEliminarReceta();
                        break;
                    case 3: // Agregar Inventario
                        menuAgregarInventario();
                        break;
                    case 4: // Revisar Inventario
                        System.out.println("\nInventario Actual: " + cm.checkInventory());
                        break;
                    case 5: // Preparar Café
                        menuPrepararCafe();
                        break;
                    case 6: // Salir
                        System.out.println("¡Gracias por usar CoffeeMaker! Apagando...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                opcion = 0;
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
                opcion = 0;
            }
        } while (opcion != 6);

        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- Menú Principal ---");
        System.out.println("1. Añadir Receta");
        System.out.println("2. Eliminar Receta");
        System.out.println("3. Agregar Inventario");
        System.out.println("4. Revisar Inventario");
        System.out.println("5. Preparar Café");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // =========================================================================
    // LÓGICA DE RECETAS
    // =========================================================================

    private static void menuAnadirReceta() {
        try {
            Recipe r = new Recipe();
            scanner.nextLine(); // Consumir la línea pendiente

            System.out.print("Nombre de la Receta: ");
            r.setName(scanner.nextLine());

            System.out.print("Precio (centavos): ");
            r.setPrice(scanner.nextInt());

            System.out.print("Cantidad de Café (unidades): ");
            r.setAmtCoffee(scanner.nextInt());

            System.out.print("Cantidad de Leche (unidades): ");
            r.setAmtMilk(scanner.nextInt());

            System.out.print("Cantidad de Azúcar (unidades): ");
            r.setAmtSugar(scanner.nextInt());

            System.out.print("Cantidad de Chocolate (unidades): ");
            r.setAmtChocolate(scanner.nextInt());

            if (cm.addRecipe(r)) {
                System.out.println(" Receta '" + r.getName() + "' añadida con éxito.");
            } else {
                System.out.println(" Fallo al añadir receta. ¿El libro está lleno?");
            }
        } catch (InputMismatchException e) {
            System.out.println(" Error: Por favor, ingrese solo números para las cantidades.");
            scanner.nextLine(); // Limpiar el buffer
        }
    }

    private static void menuEliminarReceta() {
        Recipe[] recetas = cm.getRecipes();
        mostrarRecetas(recetas);

        System.out.print("Ingrese el número (índice) de la receta a eliminar: ");
        try {
            int indice = scanner.nextInt();
            String nombreEliminado = cm.deleteRecipe(indice - 1); // Restar 1 porque el menú muestra índices desde 1

            if (nombreEliminado != null) {
                System.out.println(" Receta '" + nombreEliminado + "' eliminada correctamente.");
            } else {
                System.out.println(" Índice de receta inválido o vacío.");
            }
        } catch (InputMismatchException e) {
            System.out.println(" Error: Ingrese un número para el índice.");
            scanner.nextLine();
        }
    }

    private static void mostrarRecetas(Recipe[] recetas) {
        System.out.println("\n--- Recetas Disponibles ---");
        boolean hayRecetas = false;
        for (int i = 0; i < recetas.length; i++) {
            if (recetas[i] != null) {
                System.out.println((i + 1) + ". " + recetas[i].getName() + " ($" + recetas[i].getPrice() + ")");
                hayRecetas = true;
            }
        }
        if (!hayRecetas) {
            System.out.println("No hay recetas cargadas.");
        }
    }

    // =========================================================================
    // LÓGICA DE INVENTARIO Y COMPRA
    // =========================================================================

    private static void menuAgregarInventario() {
        scanner.nextLine(); // Consumir la línea pendiente
        System.out.println("\n--- Agregar Inventario ---");
        try {
            System.out.print("Cantidad de café a agregar: ");
            String cafe = scanner.nextLine();

            System.out.print("Cantidad de leche a agregar: ");
            String leche = scanner.nextLine();

            System.out.print("Cantidad de azúcar a agregar: ");
            String azucar = scanner.nextLine();

            System.out.print("Cantidad de chocolate a agregar: ");
            String chocolate = scanner.nextLine();

            if (cm.addInventory(cafe, leche, azucar, chocolate)) {
                System.out.println(" Inventario agregado con éxito.");
            } else {
                System.out.println(" Fallo al agregar inventario. Verifique que sean números positivos.");
            }
        } catch (Exception e) {
            System.out.println(" Error de formato en la entrada.");
        }
    }

    private static void menuPrepararCafe() {
        Recipe[] recetas = cm.getRecipes();
        mostrarRecetas(recetas);

        System.out.print("Ingrese el número (índice) de la receta a preparar: ");
        try {
            int indice = scanner.nextInt();
            System.out.print("Monto pagado (centavos): ");
            int pagado = scanner.nextInt();

            // makeCoffee usa el índice real (0-3), restamos 1 al índice mostrado (1-4)
            int cambio = cm.makeCoffee(indice - 1, pagado);

            if (cambio == pagado) {
                System.out.println("\n Falla de compra: El dinero fue devuelto ($" + pagado + ").");
                System.out.println("   Causas: Dinero insuficiente, inventario insuficiente o receta inválida.");
            } else if (cambio > 0) {
                System.out.println("\n ¡Café preparado con éxito!");
                System.out.println("   Cambio devuelto: $" + cambio);
            } else {
                System.out.println("\n ¡Café preparado con éxito!");
                System.out.println("   Pago exacto.");
            }

        } catch (InputMismatchException e) {
            System.out.println(" Error: Ingrese solo números para la receta y el monto.");
            scanner.nextLine();
        }
    }
}