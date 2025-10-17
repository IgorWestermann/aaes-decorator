package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoffeeWithAddOnsTest {

    @Test
    public void testBasicCoffeeCostAndDescription() {
        Coffee coffee = new BasicCoffee();
        assertEquals(5.0, coffee.cost(), "Basic coffee cost should be 5.0");
        assertEquals("Basic Coffee", coffee.description(), "Basic coffee description should be 'Basic Coffee'");
    }

    @Test
    public void testCoffeeWithCaramel() {
        Coffee coffee = new BasicCoffee();
        Coffee coffeeWithCaramel = new CaramelDecorator(coffee, 2);

        assertEquals(6.0, coffeeWithCaramel.cost(), "Cost should be 5.0 + (0.5 * 2) = 6.0");
        assertEquals("Basic Coffee, with 2 dash(s) of caramel", coffeeWithCaramel.description(),
                "Description should include caramel");
    }

    @Test
    public void testCoffeeWithMilk() {
        Coffee coffee = new BasicCoffee();
        Coffee coffeeWithMilk = new MilkDecorator(coffee, "almond");

        assertEquals(7.0, coffeeWithMilk.cost(), "Cost should be 5.0 + 2.0 for almond milk");
        assertEquals("Basic Coffee, with almond milk", coffeeWithMilk.description(),
                "Description should include almond milk");
    }

    @Test
    public void testCoffeeWithMultipleAddOns() {
        Coffee coffee = new BasicCoffee();
        CoffeeWithAddOns customCoffee = new CoffeeWithAddOns(coffee);

        customCoffee.addDecorator(new CaramelDecorator(coffee, 1));
        customCoffee.addDecorator(new MilkDecorator(coffee, "almond"));

        assertEquals(7.5, customCoffee.cost(), "Total cost should be 5.0 (coffee) + 0.5 (caramel) + 2.0 (milk)");
        assertEquals("Basic Coffee, with 1 dash(s) of caramel, with almond milk",
                customCoffee.description(), "Description should include caramel and almond milk");
    }

    @Test
    public void testCoffeeWithDifferentMilkTypes() {
        Coffee coffee = new BasicCoffee();

        Coffee oatMilkCoffee = new MilkDecorator(coffee, "oat");
        assertEquals(6.75, oatMilkCoffee.cost(), "Cost with oat milk should be 5.0 + 1.75");
        assertEquals("Basic Coffee, with oat milk", oatMilkCoffee.description(),
                "Description should include oat milk");

        Coffee regularMilkCoffee = new MilkDecorator(coffee, "regular");
        assertEquals(6.5, regularMilkCoffee.cost(), "Cost with regular milk should be 5.0 + 1.5");
        assertEquals("Basic Coffee, with regular milk", regularMilkCoffee.description(),
                "Description should include regular milk");
    }
}