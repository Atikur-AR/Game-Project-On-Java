
package Game_Project.environment;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

import Game_Project.assets.ImageManager;

public class IICT {

    private Image buildingImage;

    private int x;
    private int y;

    private int width = 350;
    private int height = 170;

    private int health = 100;
    private final int MAX_HEALTH = 100;

    public IICT() {

        buildingImage = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\IICT.png");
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

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return MAX_HEALTH;
    }

    public void resetHealth() {
        health = MAX_HEALTH;
    }
}
