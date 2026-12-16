package bombastic.game.graphics;

import javafx.scene.image.Image;

public class ImageLoader {

    public static Image load(String path) {
        return new Image(ImageLoader.class.getResource(path).toExternalForm());
    }

    public static Image[] loadFrames(String pathStart, int count) {
        Image[] frames = new Image[count];
        for (int i = 0; i < count; i++) {
            frames[i] = load(pathStart + i + ".png");
        }
        return frames;
    }
}