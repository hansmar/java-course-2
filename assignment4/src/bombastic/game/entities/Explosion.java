package bombastic.game.entities;

import bombastic.game.graphics.ImageLoader;
import bombastic.game.graphics.ImageStride;
import javafx.scene.image.Image;

public class Explosion extends Entity {

    private static final Image[] FRAMES = ImageLoader.loadFrames("/images/explosions/explosion_", 7);

    private double timeLeft = 500;

    public Explosion(double x, double y, double size) {
        super(x, y, size, size, new ImageStride(70, FRAMES));
    }

    @Override
    public void update(double dt) {
        timeLeft -= dt;
        if (timeLeft <= 0) {
            remove();
        }
    }

    @Override
    public boolean isOccupying() {
        return false;
    }

    @Override
    public void interact(Entity other) {
    }
}