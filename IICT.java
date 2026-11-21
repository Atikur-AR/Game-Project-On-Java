package Game_Project;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class IICT {

    private Image buildingImage;

    private int x = 306;
    private int y = 14;
    private int width = 350;
    private int height = 170;

    public IICT() {

        ImageIcon icon = new ImageIcon("E:\\Atikur\\Java\\Game_Project\\Images\\IICT.png");

        buildingImage = icon.getImage();
    }

    public void draw(Graphics g, ImageObserver observer) {

        g.drawImage(
                buildingImage,
                x,
                y,
                width,
                height,
                observer);
    }
}
