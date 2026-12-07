package Game_Project.character;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Projectile {

    private double x, y;

    private final double dx, dy;

    private final int size = 12;
    private final double speed = 0.0;

    private boolean active = true;

    public Projectile(double x, double y, double dx, double dy) {

        this.x = x;
        this.y = y;

        this.dx = dx;
        this.dy = dy;
    }

    public void update() {

        if (!active) {
            return;
        }

        x += dx * speed;
        y += dy * speed;

        if (x < 0 || x > 1000 || y < 0 || y > 560) {
            active = false;
        }
    }

    public void draw(Graphics g) {

        if (!active) {
            return;
        }

        g.setColor(Color.YELLOW);

        g.fillOval(
                (int) x - size / 2,
                (int) y - size / 2,
                size,
                size);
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
