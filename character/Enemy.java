package Game_Project.character;

import Game_Project.environment.Path;
import Game_Project.assets.ImageManager;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.image.ImageObserver;

public class Enemy {

    // Enemy Images
    private Image[] walkingFrames;

    // Enemy Position
    private double x;
    private double y;

    // Enemy Size
    private final int width = 60;
    private final int height = 90;

    // Enemy Movement
    private final double speed = 1;

    // Path Information
    private final Path path;
    private int currentPointIndex = 1;

    private boolean reachedDestination = false;

    // Animation Information
    private int currentFrame = 0;
    private int animationCounter = 0;

    private final int frameDuration = 250;

    // Constructor
    public Enemy(Path path) {

        this.path = path;

        // Load Walking Frames
        walkingFrames = new Image[2];

        walkingFrames[0] = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Enemy_Back_1.png");

        walkingFrames[1] = ImageManager.loadImage(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Enemy_Back_2.png");

        // Set Initial Position
        Point startPoint = path.getPoint(0);

        x = startPoint.x;
        y = startPoint.y;
    }

    // Update Enemy
    public void update() {

        // Stop if destination is reached
        if (reachedDestination) {
            return;
        }

        // Get Next Waypoint
        Point target = path.getPoint(currentPointIndex);

        // Calculate Distance
        double dx = target.x - x;
        double dy = target.y - y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        // Check whether Enemy reached the waypoint
        if (distance <= speed) {

            x = target.x;
            y = target.y;

            currentPointIndex++;

            // Check final destination
            if (currentPointIndex >= path.getPointCount()) {

                reachedDestination = true;
                return;
            }

        } else {

            // Move towards the target waypoint
            x += (dx / distance) * speed;
            y += (dy / distance) * speed;
        }

        // Update Walking Animation
        animationCounter += 16;

        if (animationCounter >= frameDuration) {

            currentFrame = (currentFrame + 1) % walkingFrames.length;

            animationCounter = 0;
        }
    }

    // Draw Enemy
    public void draw(Graphics g, ImageObserver observer) {

        g.drawImage(
                walkingFrames[currentFrame],
                (int) (x - width / 2.0),
                (int) (y - height),
                width,
                height,
                observer);
    }
}
