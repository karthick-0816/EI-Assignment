package designpatterns.creational.factoryusecase;

public class ArtFactory {
    public static ArtGenerator getArt(String type) {
        if (type.equalsIgnoreCase("pixel")) {
            return new PixelArt();
        } else if (type.equalsIgnoreCase("sketch")) {
            return new SketchArt();
        } else {
            return null;
        }
    }
}
