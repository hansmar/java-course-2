package bombastic.game.graphics;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class ImageStride {

    private final double timePerImage;
    private final Image[] images;
    private long startTime;

    public ImageStride(double timePerImage, Image[] images) {
        this.timePerImage = timePerImage;
        this.images = images;
        startTime = System.nanoTime();
    }

    public ImageStride(Image image) {
        this(1000, new Image[] {image});
    }

    public double getElapsedTime() {
        return (System.nanoTime() - startTime) / 1_000_000.0;
    }
    

    public void render(GraphicsContext gc, double x, double y, double width, double height) {
        int index = (int) (getElapsedTime() / timePerImage) % images.length;
        gc.drawImage(images[index], x, y, width, height);
    }

    public void reset() {
        startTime = System.nanoTime();
    }

    public boolean isFinished() {
        return getElapsedTime() >= timePerImage * images.length;
    }
}