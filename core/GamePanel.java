
package Game_Project.core;

import Game_Project.character.Student;
import Game_Project.character.Enemy;
import Game_Project.character.Projectile;
import Game_Project.environment.IICT;
import Game_Project.environment.Path;
import Game_Project.assets.ImageManager;

import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import javax.swing.KeyStroke;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.Point;

import java.util.ArrayList;
import java.util.Iterator;

public class GamePanel extends JPanel {

        private Image background;

        private IICT iict;
        private Student student;

        private Enemy[] enemies;
        private boolean[] enemyActive;

        private ArrayList<Projectile> projectiles = new ArrayList<>();

        private Path leftPath;
        private Path rightPath;

        private final int GAME_WIDTH = 1000;
        private final int GAME_HEIGHT = 560;

        private Timer gameTimer;

        private boolean shootingHeld = false;
        private long lastShotTime = 0;

        private final long SHOOT_DELAY = 500_000_000L;

        private int score = 0;

        private boolean gameOver = false;
        private boolean gameWon = false;

        public GamePanel() {

                background = ImageManager.loadImage(
                                "E:\\Atikur\\Java\\Game_Project\\Images\\Background.png");

                iict = new IICT();
                student = new Student();

                leftPath = new Path(
                                new Point(170, 553),
                                new Point(197, 387),
                                new Point(220, 299),
                                new Point(359, 210),
                                new Point(450, 160));

                rightPath = new Path(
                                new Point(1005, 518),
                                new Point(900, 437),
                                new Point(846, 330),
                                new Point(789, 283),
                                new Point(730, 268),
                                new Point(695, 250),
                                new Point(595, 185),
                                new Point(508, 161));

                iict.setPosition(306, 14);

                student.setPosition(450, 120);
                student.setGameBounds(GAME_WIDTH, GAME_HEIGHT);

                createEnemies();

                setFocusable(true);

                setupMovementKeys();

                gameTimer = new Timer(16, e -> updateGame());
                gameTimer.start();
        }

        private void createEnemies() {

                enemies = new Enemy[2];
                enemyActive = new boolean[2];

                enemies[0] = new Enemy(leftPath);
                enemies[1] = new Enemy(rightPath);

                enemyActive[0] = true;
                enemyActive[1] = true;
        }

        private void updateGame() {

                if (gameOver) {
                        repaint();
                        return;
                }

                student.update();

                // Update Enemies
                for (int i = 0; i < enemies.length; i++) {

                        if (!enemyActive[i]) {
                                continue;
                        }

                        enemies[i].update();

                        // Enemy reached IICT
                        if (enemies[i].hasReachedDestination()) {

                                iict.takeDamage(50);
                                enemyActive[i] = false;
                        }
                }

                // Shooting
                if (shootingHeld) {

                        long currentTime = System.nanoTime();

                        if (lastShotTime == 0 ||
                                        currentTime - lastShotTime >= SHOOT_DELAY) {

                                projectiles.add(student.createProjectile());

                                lastShotTime = currentTime;
                        }
                }

                // Update Projectiles and Check Collision
                Iterator<Projectile> iterator = projectiles.iterator();

                while (iterator.hasNext()) {

                        Projectile projectile = iterator.next();

                        projectile.update();

                        if (!projectile.isActive()) {
                                iterator.remove();
                                continue;
                        }

                        for (int i = 0; i < enemies.length; i++) {

                                if (!enemyActive[i]) {
                                        continue;
                                }

                                if (projectile.getBounds().intersects(
                                                enemies[i].getBounds())) {

                                        projectile.deactivate();
                                        enemyActive[i] = false;

                                        score += 10;

                                        break;
                                }
                        }

                        if (!projectile.isActive()) {
                                iterator.remove();
                        }
                }

                // Check Game Over
                if (iict.getHealth() <= 0) {

                        gameOver = true;
                        gameWon = false;
                }

                // Check whether all enemies are defeated
                boolean allEnemiesFinished = true;

                for (boolean active : enemyActive) {

                        if (active) {
                                allEnemiesFinished = false;
                                break;
                        }
                }

                if (allEnemiesFinished && !gameOver) {

                        gameOver = true;

                        gameWon = score == enemies.length * 10;
                }

                repaint();
        }

        private void setupMovementKeys() {

                bindKey(
                                KeyEvent.VK_W,
                                "moveUpW",
                                () -> student.setMovingUp(true),
                                () -> student.setMovingUp(false));

                bindKey(
                                KeyEvent.VK_S,
                                "moveDownS",
                                () -> student.setMovingDown(true),
                                () -> student.setMovingDown(false));

                bindKey(
                                KeyEvent.VK_A,
                                "moveLeftA",
                                () -> student.setMovingLeft(true),
                                () -> student.setMovingLeft(false));

                bindKey(
                                KeyEvent.VK_D,
                                "moveRightD",
                                () -> student.setMovingRight(true),
                                () -> student.setMovingRight(false));

                bindKey(
                                KeyEvent.VK_UP,
                                "moveUpArrow",
                                () -> student.setMovingUp(true),
                                () -> student.setMovingUp(false));

                bindKey(
                                KeyEvent.VK_DOWN,
                                "moveDownArrow",
                                () -> student.setMovingDown(true),
                                () -> student.setMovingDown(false));

                bindKey(
                                KeyEvent.VK_LEFT,
                                "moveLeftArrow",
                                () -> student.setMovingLeft(true),
                                () -> student.setMovingLeft(false));

                bindKey(
                                KeyEvent.VK_RIGHT,
                                "moveRightArrow",
                                () -> student.setMovingRight(true),
                                () -> student.setMovingRight(false));

                // Shooting
                bindKey(
                                KeyEvent.VK_SPACE,
                                "attack",
                                () -> {

                                        if (!gameOver && !shootingHeld) {

                                                shootingHeld = true;
                                                student.setShooting(true);
                                                lastShotTime = 0;
                                        }
                                },
                                () -> {

                                        shootingHeld = false;
                                        student.setShooting(false);
                                        lastShotTime = 0;
                                });

                // Restart
                bindKey(
                                KeyEvent.VK_R,
                                "restart",
                                () -> {

                                        if (gameOver) {
                                                restartGame();
                                        }
                                },
                                () -> {
                                });
        }

        private void bindKey(
                        int keyCode,
                        String name,
                        Runnable pressedAction,
                        Runnable releasedAction) {

                String pressedKey = name + "Pressed";
                String releasedKey = name + "Released";

                getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                                KeyStroke.getKeyStroke(keyCode, 0, false),
                                pressedKey);

                getActionMap().put(
                                pressedKey,
                                new AbstractAction() {

                                        @Override
                                        public void actionPerformed(ActionEvent e) {
                                                pressedAction.run();
                                        }
                                });

                getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                                KeyStroke.getKeyStroke(keyCode, 0, true),
                                releasedKey);

                getActionMap().put(
                                releasedKey,
                                new AbstractAction() {

                                        @Override
                                        public void actionPerformed(ActionEvent e) {
                                                releasedAction.run();
                                        }
                                });
        }

        private void restartGame() {

                score = 0;

                gameOver = false;
                gameWon = false;

                iict.resetHealth();

                projectiles.clear();

                shootingHeld = false;
                lastShotTime = 0;

                student.setShooting(false);
                student.setPosition(450, 120);

                createEnemies();

                repaint();
        }

        private void drawHUD(Graphics2D g2) {

                g2.setColor(new Color(0, 0, 0, 170));
                g2.fillRoundRect(15, 12, 220, 75, 15, 15);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 18));

                g2.drawString("Score: " + score, 30, 40);

                g2.drawString(
                                "IICT Health: " + iict.getHealth(),
                                30,
                                70);
        }

        private void drawGameOver(Graphics2D g2) {

                g2.setColor(new Color(0, 0, 0, 190));
                g2.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

                g2.setFont(new Font("Arial", Font.BOLD, 48));

                if (gameWon) {

                        g2.setColor(Color.GREEN);
                        g2.drawString("YOU WIN!", 365, 230);

                } else {

                        g2.setColor(Color.RED);
                        g2.drawString("GAME OVER", 340, 230);
                }

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 24));

                g2.drawString("Final Score: " + score, 390, 285);

                g2.setFont(new Font("Arial", Font.PLAIN, 20));

                g2.drawString(
                                "Press R to Restart",
                                390,
                                340);
        }

        @Override
        protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                g.drawImage(
                                background,
                                0,
                                0,
                                getWidth(),
                                getHeight(),
                                this);

                Graphics2D g2 = (Graphics2D) g.create();

                double scaleX = (double) getWidth() / GAME_WIDTH;
                double scaleY = (double) getHeight() / GAME_HEIGHT;

                g2.scale(scaleX, scaleY);

                iict.draw(g2, this);

                // Draw Enemies
                for (int i = 0; i < enemies.length; i++) {

                        if (enemyActive[i]) {
                                enemies[i].draw(g2, this);
                        }
                }

                // Draw Projectiles
                for (Projectile projectile : projectiles) {
                        projectile.draw(g2);
                }

                student.draw(g2, this);

                drawHUD(g2);

                if (gameOver) {
                        drawGameOver(g2);
                }

                g2.dispose();
        }
}
