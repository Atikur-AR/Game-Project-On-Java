
package Game_Project.character;

import Game_Project.assets.ImageManager;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Projectile {

    private double x;
    private double y;

    private final double dx;
    private final double dy;

    private final int size = 36;

    private final double speed = 6.0;

    private boolean active = true;

    private Image fireball;

    public Projectile(double x, double y, double dx, double dy) {

        this.x = x;
        this.y = y;

        this.dx = dx;
        this.dy = dy;

        fireball = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\FireBall.png");
    }

    public void update() {

        if (!active) {
            return;
        }

        x += dx * speed;
        y += dy * speed;

        if (x < -size || x > 1000 + size ||
                y < -size || y > 560 + size) {

            active = false;
        }
    }

    public void draw(Graphics g) {

        if (!active) {
            return;
        }

        if (fireball != null) {

            g.drawImage(
                    fireball,
                    (int) x - size / 2,
                    (int) y - size / 2,
                    size,
                    size,
                    null);

        } else {

            g.setColor(Color.YELLOW);

            g.fillOval(
                    (int) x - 6,
                    (int) y - 6,
                    12,
                    12);
        }
    }

    public Rectangle getBounds() {

        return new Rectangle(
                (int) x - size / 2,
                (int) y - size / 2,
                size,
                size);
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }
}
