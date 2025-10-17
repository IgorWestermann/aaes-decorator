package org.example;

public class CaramelDecorator extends CoffeeDecorator {
    private int caramelDashs;

    public CaramelDecorator(Coffee coffee, int caramelDashs) {
        super(coffee);
        this.caramelDashs = caramelDashs;
    }

    @Override
    public double cost() {
        return super.cost() + (0.5 * caramelDashs);
    }

    @Override
    public String description() {
        return super.description() + ", with " + caramelDashs + " dash(s) of caramel";
    }
}