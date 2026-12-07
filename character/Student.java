package Game_Project.character;

import Game_Project.assets.ImageManager;
import Game_Project.utils.Animation;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Component;

public class Student {

    private double x;
    private double y;

    private int width = 60;
    private int height = 90;

    private double speed = 2.0;

    private int gameWidth;
    private int gameHeight;

    private boolean movingUp;
    private boolean movingDown;
    private boolean movingLeft;
    private boolean movingRight;

    private boolean isMoving;

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private Direction facingDirection = Direction.DOWN;

    // Static Images
    private Image frontImage;
    private Image backImage;
    private Image leftImage;
    private Image rightImage;

    // Walking Animations
    private Animation frontAnimation;
    private Animation backAnimation;
    private Animation leftAnimation;
    private Animation rightAnimation;

    private long lastUpdateTime;

    private final String BASE_PATH = "E:\\Atikur\\Java\\Game_Project\\Images\\";

    public Student() {

        // Load Static Images
        frontImage = loadImage("Student_Front_View.png");
        backImage = loadImage("Student_Back_View.png");
        leftImage = loadImage("Student_Left_View.png");
        rightImage = loadImage("Student_Right_View.png");

        // Front Animation
        frontAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Front\\Frame_1.png"),
                        loadImage("Walking\\Front\\Frame_2.png")
                },
                120);

        // Back Animation
        backAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Back\\Frame_1.png"),
                        loadImage("Walking\\Back\\Frame_2.png")
                },
                120);

        // Left Animation
        leftAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Left\\Frame_1.png"),
                        loadImage("Walking\\Left\\Frame_2.png")
                },
                120);

        // Right Animation
        rightAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Right\\Frame_1.png"),
                        loadImage("Walking\\Right\\Frame_2.png")
                },
                120);

        lastUpdateTime = System.nanoTime();
    }

    private Image loadImage(String fileName) {

        return ImageManager.loadImage(BASE_PATH + fileName);
    }

    public void setPosition(double x, double y) {

        this.x = x;
        this.y = y;
    }

    public void setGameBounds(int width, int height) {

        this.gameWidth = width;
        this.gameHeight = height;
    }

    // Movement Controls

    public void setMovingUp(boolean value) {

        movingUp = value;

        if (value) {
            facingDirection = Direction.UP;
        }
    }

    public void setMovingDown(boolean value) {

        movingDown = value;

        if (value) {
            facingDirection = Direction.DOWN;
        }
    }

    public void setMovingLeft(boolean value) {

        movingLeft = value;

        if (value) {
            facingDirection = Direction.LEFT;
        }
    }

    public void setMovingRight(boolean value) {

        movingRight = value;

        if (value) {
            facingDirection = Direction.RIGHT;
        }
    }

    public void update() {

        // Calculate elapsed time
        long currentTime = System.nanoTime();

        long deltaTime = (currentTime - lastUpdateTime) / 1_000_000;

        lastUpdateTime = currentTime;

        double dx = 0;
        double dy = 0;

        // Calculate Movement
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

        // Normalize Diagonal Movement
        if (dx != 0 && dy != 0) {

            double diagonalSpeed = speed / Math.sqrt(2);

            dx = dx > 0 ? diagonalSpeed : -diagonalSpeed;
            dy = dy > 0 ? diagonalSpeed : -diagonalSpeed;
        }

        // Update Position
        x += dx;
        y += dy;

        // Keep Student Inside Game Window
        x = Math.max(0, Math.min(x, gameWidth - width));
        y = Math.max(0, Math.min(y, gameHeight - height));

        // Check Movement Status
        isMoving = dx != 0 || dy != 0;

        // Update Animation
        if (isMoving) {

            getCurrentAnimation().update(deltaTime);

        } else {

            resetAllAnimations();
        }
    }

    private Animation getCurrentAnimation() {

        switch (facingDirection) {

            case UP:
                return backAnimation;

            case DOWN:
                return frontAnimation;

            case LEFT:
                return leftAnimation;

            case RIGHT:
                return rightAnimation;

            default:
                return frontAnimation;
        }
    }

    private void resetAllAnimations() {

        frontAnimation.reset();
        backAnimation.reset();
        leftAnimation.reset();
        rightAnimation.reset();
    }

    private Image getCurrentImage() {

        if (isMoving) {

            return getCurrentAnimation().getCurrentFrame();
        }

        switch (facingDirection) {

            case UP:
                return backImage;

            case DOWN:
                return frontImage;

            case LEFT:
                return leftImage;

            case RIGHT:
                return rightImage;

            default:
                return frontImage;
        }
    }

    public void draw(Graphics g, Component observer) {

        Image currentImage = getCurrentImage();

        g.drawImage(
                currentImage,
                (int) x,
                (int) y,
                width,
                height,
                observer);
    }

public Projectile createProjectile() {

    double dx = 0;
    double dy = 0;

    switch (facingDirection) {

        case UP:
            dy = -1;
            break;

        case DOWN:
            dy = 1;
            break;

        case LEFT:
            dx = -1;
            break;

        case RIGHT:
            dx = 1;
            break;
    }

    double startX = x + width / 2.0;
    double startY = y + height / 2.0;

    return new Projectile(startX, startY, dx, dy);
}

}
