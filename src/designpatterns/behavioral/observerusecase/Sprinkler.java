package designpatterns.behavioral.observerusecase;

public class Sprinkler implements Observer {
    @Override
    public void update(String condition, double value) {
        if (condition.equals("moisture") && value < 30) {
            System.out.println("Sprinkler ON: moisture low (" + value + ")");
        }
    }
}
