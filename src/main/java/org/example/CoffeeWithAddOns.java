package org.example;

import java.util.ArrayList;
import java.util.List;

public class CoffeeWithAddOns implements Coffee {
    private Coffee coffee;
    private List<CoffeeDecorator> addOns = new ArrayList<>();

    public CoffeeWithAddOns(Coffee coffee) {
        this.coffee = coffee;
    }

    public void addDecorator(CoffeeDecorator decorator) {
        addOns.add(decorator);
    }

    @Override
    public double cost() {
        double totalCost = coffee.cost();
        for (CoffeeDecorator decorator : addOns) {
            totalCost += decorator.cost() - coffee.cost();
        }
        return totalCost;
    }

    @Override
    public String description() {
        StringBuilder description = new StringBuilder(coffee.description());
        for (CoffeeDecorator decorator : addOns) {
            description.append(decorator.description().replace(coffee.description(), ""));
        }
        return description.toString();
    }
}
