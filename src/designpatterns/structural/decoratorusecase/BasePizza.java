package designpatterns.structural.decoratorusecase;

public class BasePizza implements Pizza {
    private String size;

    public BasePizza(String size) {
        this.size = size;
    }

    @Override
    public String getDescription() {
        return size + " Base Pizza";
    }

    @Override
    public double getCost() {
        switch (size.toLowerCase()) {
            case "small": return 5.0;
            case "medium": return 8.0;
            case "large": return 12.0;
            default: return 8.0;
        }
    }
}
