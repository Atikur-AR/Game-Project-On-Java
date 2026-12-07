
package Game_Project.assets;

import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

public class ImageManager {

    private static final Map<String, Image> images = new HashMap<>();

    private ImageManager() {
        // Prevent Object Creation
    }

    public static Image loadImage(String path) {

        // Check Cache
        if (images.containsKey(path)) {
            return images.get(path);
        }

        // Load Image
        ImageIcon icon = new ImageIcon(path);

        // Check Loading Error
        if (icon.getIconWidth() <= 0) {
            throw new RuntimeException(
                    "Image could not be loaded: " + path);
        }

        // Store Image
        Image image = icon.getImage();

        images.put(path, image);

        return image;
    }
}
