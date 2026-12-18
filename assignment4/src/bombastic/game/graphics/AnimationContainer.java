package bombastic.game.graphics;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;

public class AnimationContainer<T extends Animatable> {

    private final List<T> animations = new ArrayList<>();

    public void add(T animation) {
        animations.add(animation);
    }

    public void renderAnimations(GraphicsContext gc) {
        animations.removeIf(animation -> !animation.isActive());
        for (T animation : animations) {
            animation.renderAnimation(gc);
        }
    }
}   