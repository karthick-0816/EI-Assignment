package designpatterns.behavioral.observerusecase;

public class UVLamp implements Observer {
    @Override
    public void update(String condition, double value) {
        if (condition.equals("light") && value < 50) {
            System.out.println("UV Lamp ON: light intensity low (" + value + ")");
        }
    }
}
