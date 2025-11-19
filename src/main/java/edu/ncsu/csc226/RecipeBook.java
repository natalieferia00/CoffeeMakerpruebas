package edu.ncsu.csc226;

/**
 * Almacena y administra un conjunto fijo de 4 recetas.
 */
public class RecipeBook {

    private final Recipe[] recipes;
    private static final int MAX_RECIPES = 4;

    public RecipeBook() {
        recipes = new Recipe[MAX_RECIPES];
    }

    public boolean addRecipe(Recipe r) {
        if (r == null || r.getName().isEmpty()) { return false; }

        for (int i = 0; i < recipes.length; i++) {
            if (recipes[i] == null) {
                recipes[i] = r;
                return true;
            }
        }
        return false; // Libro lleno
    }

    public String deleteRecipe(int recipeToDel) {
        if (recipeToDel >= 0 && recipeToDel < recipes.length && recipes[recipeToDel] != null) {
            String recipeName = recipes[recipeToDel].getName();
            recipes[recipeToDel] = null;
            return recipeName;
        }
        return null;
    }

    public String editRecipe(int recipeToEdit, Recipe newRecipe) {
        if (recipeToEdit >= 0 && recipeToEdit < recipes.length && recipes[recipeToEdit] != null) {
            String originalName = recipes[recipeToEdit].getName();
            recipes[recipeToEdit] = newRecipe;
            return originalName;
        }
        return null;
    }

    public Recipe[] getRecipes() {
        return recipes;
    }
}