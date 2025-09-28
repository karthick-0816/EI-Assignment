package designpatterns.creational.factoryusecase;

public class PixelArt implements ArtGenerator {
    @Override
    public void generateArt() {
        System.out.println("Generating a colorful Pixel Art piece...");
    }
}
