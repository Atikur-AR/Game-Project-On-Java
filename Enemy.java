package Game_Project;

import javax.swing.ImageIcon;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Component;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Rectangle;

public class Enemy {

    // Enemy Information
    private String name;
    private Image image;

    // Enemy Position
    private double x;
    private double y;

    // Enemy Size
    private int width;
    private int height;

    // Constructor
    public Enemy(
            String name,
            String imagePath,
            double x,
            double y,
            int width,
            int height) {

        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        ImageIcon icon = new ImageIcon(imagePath);

        if (icon.getIconWidth() > 0) {
            image = icon.getImage();
        } else {
            System.out.println("Enemy image not found: " + imagePath);
        }
    }

    // Draw Enemy
    public void draw(Graphics2D g, Component observer) {

        Graphics2D g2 = (Graphics2D) g.create();

        // Draw Enemy Image
        if (image != null) {
            g2.drawImage(
                    image,
                    (int) x,
                    (int) y,
                    width,
                    height,
                    observer);
        } else {
            g2.setColor(Color.GRAY);
            g2.fillRoundRect(
                    (int) x,
                    (int) y,
                    width,
                    height,
                    15,
                    15);
        }

        // Draw Enemy Name
        g2.setFont(new Font("Arial", Font.BOLD, 14));

        FontMetrics metrics = g2.getFontMetrics();

        int nameWidth = metrics.stringWidth(name);

        int nameX = (int) (x + (width - nameWidth) / 2);
        int nameY = (int) y - 8;

        g2.setColor(Color.WHITE);
        g2.drawString(name, nameX, nameY);

        g2.dispose();
    }

    // Change Enemy Position
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Get Enemy Position and Size
    public Rectangle getBounds() {
        return new Rectangle(
                (int) x,
                (int) y,
                width,
                height);
    }

    public String getName() {
        return name;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
