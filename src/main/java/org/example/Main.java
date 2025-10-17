package org.example;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new BasicCoffee();
        CoffeeWithAddOns customCoffee = new CoffeeWithAddOns(coffee);

        customCoffee.addDecorator(new CaramelDecorator(coffee, 1));
        customCoffee.addDecorator(new MilkDecorator(coffee, "almond"));

        System.out.println(customCoffee.description());
        System.out.println("Total cost: $" + customCoffee.cost());
    }
}