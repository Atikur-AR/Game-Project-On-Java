package Game_Project;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class Student {

    private Image studentImage;

    private int x;
    private int y;

    private int width = 70;
    private int height = 50;

    private int speed = 2;

    private boolean movingUp;
    private boolean movingDown;
    private boolean movingLeft;
    private boolean movingRight;

    private int gameWidth;
    private int gameHeight;

    public Student() {
        ImageIcon icon = new ImageIcon("E:\\Atikur\\Java\\Game_Project\\Images\\Student.png");
        studentImage = icon.getImage();
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setGameBounds(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }

    public void setMovingUp(boolean moving) {
        movingUp = moving;
    }

    public void setMovingDown(boolean moving) {
        movingDown = moving;
    }

    public void setMovingLeft(boolean moving) {
        movingLeft = moving;
    }

    public void setMovingRight(boolean moving) {
        movingRight = moving;
    }

    public void update() {

        int dx = 0;
        int dy = 0;

        if (movingUp) {
            dy -= speed;
        }

        if (movingDown) {
            dy += speed;
        }

        if (movingLeft) {
            dx -= speed;
        }

        if (movingRight) {
            dx += speed;
        }

        if (dx != 0 && dy != 0) {
            dx = (int) (dx * 0.7071);
            dy = (int) (dy * 0.7071);
        }

        x += dx;
        y += dy;

        x = Math.max(0, Math.min(x, gameWidth - width));
        y = Math.max(0, Math.min(y, gameHeight - height));
    }

    public void draw(Graphics g, ImageObserver observer) {
        g.drawImage(studentImage, x, y, width, height, observer);
    }
}
