package designpatterns.creational.factoryusecase;

public class SketchArt implements ArtGenerator {
    @Override
    public void generateArt() {
        System.out.println("Creating a beautiful Sketch Art drawing...");
    }
}
