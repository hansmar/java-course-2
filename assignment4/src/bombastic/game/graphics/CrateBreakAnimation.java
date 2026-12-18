package bombastic.game.graphics;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class CrateBreakAnimation implements Animatable {

    private static final Image[] FRAMES = ImageLoader.loadFrames("/images/crate_break/crate_break_0", 8);

    private final double x;
    private final double y;
    private final double size;
    private final ImageStride imageStride = new ImageStride(60, FRAMES);

    public CrateBreakAnimation(double x, double y, double size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    @Override
    public void renderAnimation(GraphicsContext gc) {
        imageStride.render(gc, x, y, size, size);
    }

    @Override
    public boolean isActive() {
        return !imageStride.isFinished();
    }
}