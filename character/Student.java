
package Game_Project.character;

import Game_Project.assets.ImageManager;
import Game_Project.utils.Animation;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Component;
import java.awt.Rectangle;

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
    private boolean shooting;

    // Student Health
    private int health = 100;
    private final int MAX_HEALTH = 100;

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private Direction facingDirection = Direction.DOWN;

    private Image frontImage;
    private Image backImage;
    private Image leftImage;
    private Image rightImage;

    private Image frontGunImage;
    private Image backGunImage;
    private Image leftGunImage;
    private Image rightGunImage;

    private Animation frontAnimation;
    private Animation backAnimation;
    private Animation leftAnimation;
    private Animation rightAnimation;

    private long lastUpdateTime;

    private final String BASE_PATH = "E:\\Atikur\\Java\\Game_Project\\Images\\";

    public Student() {

        frontImage = loadImage("Student_Front_View.png");
        backImage = loadImage("Student_Back_View.png");
        leftImage = loadImage("Student_Left_View.png");
        rightImage = loadImage("Student_Right_View.png");

        frontGunImage = loadImage("Student_Front_Gun.png");
        backGunImage = loadImage("Student_Back_Gun.png");
        leftGunImage = loadImage("Student_Left_Gun.png");
        rightGunImage = loadImage("Student_Right_Gun.png");

        frontAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Front\\Frame_1.png"),
                        loadImage("Walking\\Front\\Frame_2.png")
                },
                120);

        backAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Back\\Frame_1.png"),
                        loadImage("Walking\\Back\\Frame_2.png")
                },
                120);

        leftAnimation = new Animation(
                new Image[] {
                        loadImage("Walking\\Left\\Frame_1.png"),
                        loadImage("Walking\\Left\\Frame_2.png")
                },
                120);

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

    public void setShooting(boolean value) {
        shooting = value;
    }

    public void setMovingUp(boolean value) {
        movingUp = value;
        if (value)
            facingDirection = Direction.UP;
    }

    public void setMovingDown(boolean value) {
        movingDown = value;
        if (value)
            facingDirection = Direction.DOWN;
    }

    public void setMovingLeft(boolean value) {
        movingLeft = value;
        if (value)
            facingDirection = Direction.LEFT;
    }

    public void setMovingRight(boolean value) {
        movingRight = value;
        if (value)
            facingDirection = Direction.RIGHT;
    }

    public void update() {

        long currentTime = System.nanoTime();

        long deltaTime = (currentTime - lastUpdateTime) / 1_000_000;

        lastUpdateTime = currentTime;

        double dx = 0;
        double dy = 0;

        if (movingUp)
            dy -= speed;
        if (movingDown)
            dy += speed;
        if (movingLeft)
            dx -= speed;
        if (movingRight)
            dx += speed;

        if (dx != 0 && dy != 0) {

            double diagonalSpeed = speed / Math.sqrt(2);

            dx = dx > 0 ? diagonalSpeed : -diagonalSpeed;
            dy = dy > 0 ? diagonalSpeed : -diagonalSpeed;
        }

        x += dx;
        y += dy;

        x = Math.max(0, Math.min(x, gameWidth - width));
        y = Math.max(0, Math.min(y, gameHeight - height));

        isMoving = dx != 0 || dy != 0;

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

        if (shooting) {

            switch (facingDirection) {
                case UP:
                    return backGunImage;

                case DOWN:
                    return frontGunImage;

                case LEFT:
                    return leftGunImage;

                case RIGHT:
                    return rightGunImage;

                default:
                    return frontGunImage;
            }
        }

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

    // Create Projectile
    public Projectile createProjectile() {

        double startX = x + width / 2.0;
        double startY = y + height / 2.0;

        double dx = 0;
        double dy = 0;

        switch (facingDirection) {

            case UP:
                dx = 0;
                dy = -1;

                startX = x + width / 2.0;
                startY = y + height * 0.18;
                break;

            case DOWN:
                dx = 0;
                dy = 1;

                startX = x + width * (482.0 / 1024.0);
                startY = y + height * (274.0 / 1536.0);
                break;

            case LEFT:
                dx = -1;
                dy = 0;

                startX = x + width * 0.27;
                startY = y + height * 0.48;
                break;

            case RIGHT:
                dx = 1;
                dy = 0;

                startX = x + width * 0.73;
                startY = y + height * 0.48;
                break;
        }

        return new Projectile(startX, startY, dx, dy);
    }

    // Student Health System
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

    // Collision Bounds
    public Rectangle getBounds() {
        return new Rectangle(
                (int) x,
                (int) y,
                width,
                height);
    }

    // Position getters for Student Health Bar
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Reset controls after game restart
    public void resetControls() {

        movingUp = false;
        movingDown = false;
        movingLeft = false;
        movingRight = false;

        shooting = false;
        isMoving = false;

        facingDirection = Direction.DOWN;

        lastUpdateTime = System.nanoTime();
        resetAllAnimations();
    }
}
