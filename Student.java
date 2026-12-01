
package Game_Project;

import javax.swing.ImageIcon;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class Student {

    // Direction Images

    private Image studentFrontImage;
    private Image studentBackImage;
    private Image studentLeftImage;
    private Image studentRightImage;

    // Student Position
    
    private double x;
    private double y;

    // Student Size

    private final int width = 60;
    private final int height = 90;

    // Movement Speed

    private final double speed = 2.0;

    // Movement States

    private boolean movingUp;
    private boolean movingDown;
    private boolean movingLeft;
    private boolean movingRight;

    private boolean isMoving;

    // Game Boundary

    private int gameWidth;
    private int gameHeight;

    // Facing Direction

    private enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    private Direction facingDirection = Direction.DOWN;

    // Walking Animation

    private long animationTime = 0;

    private final int animationCycle = 240;

    private final double bounceHeight = 3.0;

    // Constructor

    public Student() {

        studentFrontImage = new ImageIcon(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Student_Front_View.png").getImage();

        studentBackImage = new ImageIcon(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Student_Back_View.png").getImage();

        studentLeftImage = new ImageIcon(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Student_Left_View.png").getImage();

        studentRightImage = new ImageIcon(
                "E:\\Atikur\\Java\\Game_Project\\Images\\Student_Right_View.png").getImage();
    }

    // Set Initial Position

    public void setPosition(int x, int y) {

        this.x = x;
        this.y = y;
    }

    // Set Game Boundary

    public void setGameBounds(int gameWidth, int gameHeight) {

        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }

    // Movement Control Methods

    public void setMovingUp(boolean moving) {

        movingUp = moving;

        if (moving) {
            facingDirection = Direction.UP;
        }
    }

    public void setMovingDown(boolean moving) {

        movingDown = moving;

        if (moving) {
            facingDirection = Direction.DOWN;
        }
    }

    public void setMovingLeft(boolean moving) {

        movingLeft = moving;

        if (moving) {
            facingDirection = Direction.LEFT;
        }
    }

    public void setMovingRight(boolean moving) {

        movingRight = moving;

        if (moving) {
            facingDirection = Direction.RIGHT;
        }
    }

    // Update Student

    public void update() {

        double dx = 0;
        double dy = 0;

        // Calculate Movement Direction

        if (movingUp) {
            dy -= 1;
        }

        if (movingDown) {
            dy += 1;
        }

        if (movingLeft) {
            dx -= 1;
        }

        if (movingRight) {
            dx += 1;
        }

        // Normalize Diagonal Movement

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance != 0) {

            dx = (dx / distance) * speed;
            dy = (dy / distance) * speed;
        }

        // Update Position

        x += dx;
        y += dy;

        // Apply Game Boundary

        x = Math.max(0, Math.min(x, gameWidth - width));

        y = Math.max(0, Math.min(y, gameHeight - height));

        // Check Actual Movement

        isMoving = (dx != 0 || dy != 0);

        if (isMoving) {

            animationTime += 16;

            animationTime %= animationCycle;

        } else {

            animationTime = 0;
        }
    }

    // Get Current Image

    private Image getCurrentImage() {

        switch (facingDirection) {

            case UP:
                return studentBackImage;

            case DOWN:
                return studentFrontImage;

            case LEFT:
                return studentLeftImage;

            case RIGHT:
                return studentRightImage;

            default:
                return studentFrontImage;
        }
    }

    // Calculate Walking Animation

    private double getWalkingOffset() {

        if (!isMoving) {
            return 0;
        }

        double angle = (animationTime * 2.0 * Math.PI)
                / animationCycle;

        return -Math.sin(angle) * bounceHeight;
    }

    // Draw Student

    public void draw(Graphics g, ImageObserver observer) {

        Image currentImage = getCurrentImage();

        int drawY = (int) Math.round(y + getWalkingOffset());

        g.drawImage(
                currentImage,
                (int) x,
                drawY,
                width,
                height,
                observer);
    }
}
