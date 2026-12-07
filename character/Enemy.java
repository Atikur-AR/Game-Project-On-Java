
package Game_Project.character;

import Game_Project.environment.Path;
import Game_Project.assets.ImageManager;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;

public class Enemy {

    private Image[] walkingFrames;

    private double x;
    private double y;

    private final int width = 60;
    private final int height = 90;

    private double speed;

    private final Path path;

    private int currentPointIndex = 1;

    private boolean reachedDestination = false;

    private int currentFrame = 0;
    private int animationCounter = 0;

    private final int frameDuration = 250;

    public Enemy(Path path, double speed) {

        this.path = path;
        this.speed = speed;

        walkingFrames = new Image[2];

        walkingFrames[0] = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Enemy_Back_1.png");

        walkingFrames[1] = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Enemy_Back_2.png");

        Point startPoint = path.getPoint(0);

        x = startPoint.x;
        y = startPoint.y;
    }

    public void update() {

        if (reachedDestination) {
            return;
        }

        Point target = path.getPoint(currentPointIndex);

        double dx = target.x - x;
        double dy = target.y - y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= speed) {

            x = target.x;
            y = target.y;

            currentPointIndex++;

            if (currentPointIndex >= path.getPointCount()) {

                reachedDestination = true;
                return;
            }

        } else {

            x += (dx / distance) * speed;
            y += (dy / distance) * speed;
        }

        animationCounter += 16;

        if (animationCounter >= frameDuration) {

            currentFrame = (currentFrame + 1) % walkingFrames.length;

            animationCounter = 0;
        }
    }

    public void draw(Graphics g, ImageObserver observer) {

        g.drawImage(
                walkingFrames[currentFrame],
                (int) (x - width / 2.0),
                (int) (y - height),
                width,
                height,
                observer);
    }

    public boolean hasReachedDestination() {
        return reachedDestination;
    }

    public Rectangle getBounds() {

        return new Rectangle(
                (int) (x - width / 2.0),
                (int) (y - height),
                width,
                height);
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }
}
