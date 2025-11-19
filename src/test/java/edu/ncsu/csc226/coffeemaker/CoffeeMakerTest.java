package edu.ncsu.csc226.coffeemaker;

import edu.ncsu.csc226.CoffeeMaker;
import edu.ncsu.csc226.Recipe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoffeeMakerTest {

    private CoffeeMaker cm;
    private Recipe recipe1;
    private Recipe recipe2;

    @BeforeEach
    void setUp() throws Exception {
        // Inicializar el CoffeeMaker
        cm = new CoffeeMaker();

        // 1. Crear Receta de Prueba 1: Café Sencillo (Asumiendo que Recipe tiene setters)
        recipe1 = new Recipe();
        recipe1.setName("CafeSencillo");
        recipe1.setPrice(50);
        recipe1.setAmtCoffee(3);
        recipe1.setAmtMilk(0);
        recipe1.setAmtSugar(0);
        recipe1.setAmtChocolate(0);

        // 2. Crear Receta de Prueba 2: Cafe con Leche
        recipe2 = new Recipe();
        recipe2.setName("CafeLeche");
        recipe2.setPrice(70);
        recipe2.setAmtCoffee(2);
        recipe2.setAmtMilk(2);
        recipe2.setAmtSugar(1);
        recipe2.setAmtChocolate(0);

        // Limpiar inventario y recetas, si es necesario, y añadir la receta 1
        cm.addRecipe(recipe1);
        cm.addInventory("100", "100", "100", "100"); // Inventario abundante
    }

    // =========================================================================
    // PRUEBAS DE INVENTARIO
    // =========================================================================

    @Test
    void testAddInventory_ValidInput() {
        // Inventario con números positivos
        assertTrue(cm.addInventory("5", "10", "15", "20"),
                "Debe aceptar entradas numéricas positivas.");
    }

    @Test
    void testAddInventory_NegativeInput() {
        // Intentar agregar inventario con valores negativos
        assertFalse(cm.addInventory("5", "-1", "15", "20"),
                "Debe rechazar cualquier valor negativo.");
    }

    @Test
    void testAddInventory_NonNumericInput() {
        // Intentar agregar inventario con texto
        assertFalse(cm.addInventory("cafe", "10", "15", "20"),
                "Debe rechazar entradas no numéricas.");
    }

    // =========================================================================
    // PRUEBAS DE PREPARACIÓN DE CAFÉ (makeCoffee)
    // =========================================================================

    @Test
    void testMakeCoffee_SuccessfulPurchase() {
        // Receta 0 (CafeSencillo) cuesta 50. Paga 100.
        int cambio = cm.makeCoffee(0, 100);
        assertEquals(50, cambio,
                "El cambio devuelto debe ser 50 (100 - 50).");
        // Nota: Asumimos que la lógica interna de inventario funciona y se actualiza.
    }

    @Test
    void testMakeCoffee_InsufficientPayment() {
        // Receta 0 cuesta 50. Paga 40.
        int dineroPagado = 40;
        int cambio = cm.makeCoffee(0, dineroPagado);
        assertEquals(dineroPagado, cambio,
                "Si el pago es insuficiente, debe devolver la cantidad pagada (40).");
    }

    @Test
    void testMakeCoffee_InvalidRecipeIndex() {
        // Intentar una receta en un índice no existente (índice 3, por ejemplo)
        int dineroPagado = 100;
        int cambio = cm.makeCoffee(3, dineroPagado);
        assertEquals(dineroPagado, cambio,
                "Si el índice de la receta es inválido, debe devolver la cantidad pagada.");
    }


}