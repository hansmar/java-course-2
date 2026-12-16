package bombastic.game.entities;

import bombastic.game.graphics.ImageStride;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Entity {

    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected ImageStride imageStride;
    private boolean removed = false;

    public Entity(double x, double y, double width, double height, ImageStride imageStride) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.imageStride = imageStride;
    }

    public Entity(double x, double y, double width, double height, Image image) {
        this(x, y, width, height, new ImageStride(image));
    }

    public double getPositionX() {
        return x;
    }

    public double getPositionY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void remove() {
        removed = true;
    }

    public boolean isRemoved() {
        return removed;
    }

    public abstract boolean isOccupying();

    public abstract void interact(Entity other);

    public void update(double dt) {
    }

    public void render(GraphicsContext gc) {
        imageStride.render(gc, x, y, width, height);
    }
}