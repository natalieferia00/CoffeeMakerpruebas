package edu.ncsu.csc226;

/**
 * Representa una receta en el sistema CoffeeMaker.
 */
public class Recipe {

    private String name;
    private int price;
    private int amtCoffee;
    private int amtMilk;
    private int amtSugar;
    private int amtChocolate;

    public Recipe() {
        this.name = "";
    }

    // --- Getters ---
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getAmtCoffee() { return amtCoffee; }
    public int getAmtMilk() { return amtMilk; }
    public int getAmtSugar() { return amtSugar; }
    public int getAmtChocolate() { return amtChocolate; }

    // --- Setters ---
    public void setName(String name) {
        if (name != null) { this.name = name; }
    }

    public void setPrice(int price) {
        if (price >= 0) { this.price = price; }
    }

    public void setAmtCoffee(int amtCoffee) {
        if (amtCoffee >= 0) { this.amtCoffee = amtCoffee; }
    }

    public void setAmtMilk(int amtMilk) {
        if (amtMilk >= 0) { this.amtMilk = amtMilk; }
    }

    public void setAmtSugar(int amtSugar) {
        if (amtSugar >= 0) { this.amtSugar = amtSugar; }
    }

    public void setAmtChocolate(int amtChocolate) {
        if (amtChocolate >= 0) { this.amtChocolate = amtChocolate; }
    }
}