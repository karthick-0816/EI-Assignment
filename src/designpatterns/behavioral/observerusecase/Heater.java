package designpatterns.behavioral.observerusecase;

public class Heater implements Observer {
    @Override
    public void update(String condition, double value) {
        if (condition.equals("temperature") && value < 18) {
            System.out.println("Heater ON: temperature too low (" + value + ")");
        }
    }
}
