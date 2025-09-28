package designpatterns.structural.adapterusecase;

public class IRTVAdapter implements SmartDevice {
    private IRTV irTV;

    public IRTVAdapter(IRTV irTV) {
        this.irTV = irTV;
    }

    @Override
    public void turnOn() {
        irTV.powerOn(); // adapts SmartDevice interface to IR TV
    }

    @Override
    public void turnOff() {
        irTV.powerOff();
    }
}
