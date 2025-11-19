package edu.ncsu.csc226;

public class CoffeeMaker {

    private RecipeBook recipeBook;
    private Inventory inventory;

    public CoffeeMaker() {
        recipeBook = new RecipeBook();
        inventory = new Inventory();
    }

    public boolean addRecipe(Recipe r) { return recipeBook.addRecipe(r); }
    public String deleteRecipe(int recipeToDel) { return recipeBook.deleteRecipe(recipeToDel); }
    public String editRecipe(int recipeToEdit, Recipe newRecipe) { return recipeBook.editRecipe(recipeToEdit, newRecipe); }
    public Recipe[] getRecipes() { return recipeBook.getRecipes(); }
    public String checkInventory() { return inventory.toString(); }

    /**
     * Agrega inventario.
     */
    public boolean addInventory(String amtCoffee, String amtMilk, String amtSugar, String amtChocolate) {
        try {
            int coffee = Integer.parseInt(amtCoffee);
            int milk = Integer.parseInt(amtMilk);
            int sugar = Integer.parseInt(amtSugar);
            int chocolate = Integer.parseInt(amtChocolate);

            if (coffee >= 0 && milk >= 0 && sugar >= 0 && chocolate >= 0) {
                inventory.addCoffee(coffee);
                inventory.addMilk(milk);
                inventory.addSugar(sugar);
                inventory.addChocolate(chocolate);
                return true;
            } else {
                return false; // Error: valores negativos
            }
        } catch (NumberFormatException e) {
            return false; // Error: entrada no numérica
        }
    }

    /**
     * Prepara café.
     * @param recipeToChoose El índice de la receta.
     * @param amtPaid El dinero pagado.
     * @return El cambio restante, o la cantidad pagada si la compra falla.
     */
    public int makeCoffee(int recipeToChoose, int amtPaid) {
        Recipe[] recipes = recipeBook.getRecipes();

        // 1. Verificar si la receta es válida
        if (recipeToChoose >= 0 && recipeToChoose < recipes.length && recipes[recipeToChoose] != null) {
            Recipe r = recipes[recipeToChoose];

            // 2. Verificar si el cliente pagó lo suficiente
            if (amtPaid >= r.getPrice()) {

                // 3. Verificar si hay suficiente inventario
                if (inventory.enoughIngredients(r)) {

                    // 4. Preparar el café y actualizar inventario
                    inventory.useIngredients(r);
                    return amtPaid - r.getPrice(); // Devolver el cambio

                } else {
                    return amtPaid; // No hay inventario (Devolver todo el dinero)
                }
            } else {
                return amtPaid; // Dinero insuficiente (Devolver todo el dinero)
            }
        } else {
            return amtPaid; // Receta inválida (Devolver todo el dinero)
        }
    }
}