package designpatterns.behavioral.observerusecase;

import java.util.ArrayList;
import java.util.List;

public class Greenhouse {
    private final List<Observer> devices = new ArrayList<>();

    public void addDevice(Observer o) {
        devices.add(o);
    }

    public void removeDevice(Observer o) {
        devices.remove(o);
    }

    public void setCondition(String condition, double value) {
        System.out.println("Greenhouse: " + condition + " changed to " + value);
        for (Observer o : devices) {
            o.update(condition, value);
        }
    }
}
