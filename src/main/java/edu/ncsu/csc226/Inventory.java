package edu.ncsu.csc226;

/**
 * Almacena las cantidades de ingredientes disponibles.
 */
public class Inventory {

    private int coffee;
    private int milk;
    private int sugar;
    private int chocolate;
    private static final int INITIAL_INVENTORY = 15; // Inventario inicial

    public Inventory() {
        coffee = INITIAL_INVENTORY;
        milk = INITIAL_INVENTORY;
        sugar = INITIAL_INVENTORY;
        chocolate = INITIAL_INVENTORY;
    }

    // --- Métodos de Adición ---
    public void addCoffee(int amtCoffee) { if (amtCoffee >= 0) { coffee += amtCoffee; } }
    public void addMilk(int amtMilk) { if (amtMilk >= 0) { milk += amtMilk; } }
    public void addSugar(int amtSugar) { if (amtSugar >= 0) { sugar += amtSugar; } }
    public void addChocolate(int amtChocolate) { if (amtChocolate >= 0) { chocolate += amtChocolate; } }

    // --- Métodos de Verificación y Uso ---

    /**
     * Verifica si hay suficientes ingredientes para una receta.
     */
    public boolean enoughIngredients(Recipe r) {
        // La condición debe ser 'mayor o igual'.
        return coffee >= r.getAmtCoffee() &&
                milk >= r.getAmtMilk() &&
                sugar >= r.getAmtSugar() &&
                chocolate >= r.getAmtChocolate();
    }

    /**
     * Consume los ingredientes de la receta.
     */
    public void useIngredients(Recipe r) {
        if (enoughIngredients(r)) {
            coffee -= r.getAmtCoffee();
            milk -= r.getAmtMilk();
            sugar -= r.getAmtSugar();
            chocolate -= r.getAmtChocolate();
        }
    }

    // --- Getters y toString ---
    public int getCoffee() { return coffee; }
    public int getMilk() { return milk; }
    public int getSugar() { return sugar; }
    public int getChocolate() { return chocolate; }

    @Override
    public String toString() {
        return "Café: " + coffee + ", Leche: " + milk + ", Azúcar: " + sugar + ", Chocolate: " + chocolate;
    }
}