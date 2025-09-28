package designpatterns.structural.decoratorusecase;

public class SpicyTopping extends PizzaDecorator {

    public SpicyTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Spicy Topping";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 1.5;
    }
}
