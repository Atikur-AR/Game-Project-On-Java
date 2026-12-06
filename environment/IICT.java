package Game_Project.environment;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class IICT {

    private Image buildingImage;

    private int x;
    private int y;
    private int width = 350;
    private int height = 170;

    public IICT() {

        ImageIcon icon = new ImageIcon("E:\\Atikur\\Java\\Game_Project\\Images\\IICT.png");

        buildingImage = icon.getImage();
    }

    public void setPosition(int x, int y) {

        this.x = x;
        this.y = y;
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
