
package Game_Project.core;

import Game_Project.character.Student;
import Game_Project.manager.GameManager;
import Game_Project.ui.HUD;
import Game_Project.ui.GameState;
import Game_Project.assets.ImageManager;

import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import javax.swing.KeyStroke;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel {

        private Image background;

        private Student student;
        private GameManager gameManager;
        private HUD hud;

        private final int GAME_WIDTH = 1000;
        private final int GAME_HEIGHT = 560;

        private Timer gameTimer;

        private boolean shootingHeld = false;

        private long lastShotTime = 0;

        private final long SHOOT_DELAY = 500_000_000L;

        private int selectedDuration = 300;
        private String selectedDifficulty = "Normal";

        public GamePanel() {

                background = ImageManager.loadImage(
                                "E:\\Atikur\\Java\\Game_Project\\Images\\Background.png");

                student = new Student();

                gameManager = new GameManager();

                hud = new HUD();

                student.setPosition(450, 120);

                student.setGameBounds(
                                GAME_WIDTH,
                                GAME_HEIGHT);

                setFocusable(true);

                setupMovementKeys();

                gameTimer = new Timer(16, e -> updateGame());

                gameTimer.start();
        }

        public void startGame(int duration, String difficulty) {

                selectedDuration = duration;
                selectedDifficulty = difficulty;

                student.setPosition(450, 120);

                student.resetHealth();
                student.resetControls();

                shootingHeld = false;
                lastShotTime = 0;

                gameManager.startGame(duration, difficulty);

                requestFocusInWindow();

                repaint();
        }

        private void updateGame() {

                if (!gameManager.isGameStarted() ||
                                gameManager.getGameState() != GameState.PLAYING) {

                        repaint();
                        return;
                }

                student.update();

                gameManager.update(student);

                if (shootingHeld &&
                                gameManager.getGameState() == GameState.PLAYING) {

                        long currentTime = System.nanoTime();

                        if (lastShotTime == 0 ||
                                        currentTime - lastShotTime >= SHOOT_DELAY) {

                                gameManager.addProjectile(
                                                student.createProjectile());

                                lastShotTime = currentTime;
                        }
                }

                repaint();
        }

        private void setupMovementKeys() {

                // WASD
                bindKey(KeyEvent.VK_W, "moveUpW",
                                () -> student.setMovingUp(true),
                                () -> student.setMovingUp(false));

                bindKey(KeyEvent.VK_S, "moveDownS",
                                () -> student.setMovingDown(true),
                                () -> student.setMovingDown(false));

                bindKey(KeyEvent.VK_A, "moveLeftA",
                                () -> student.setMovingLeft(true),
                                () -> student.setMovingLeft(false));

                bindKey(KeyEvent.VK_D, "moveRightD",
                                () -> student.setMovingRight(true),
                                () -> student.setMovingRight(false));

                // Arrow Keys
                bindKey(KeyEvent.VK_UP, "moveUpArrow",
                                () -> student.setMovingUp(true),
                                () -> student.setMovingUp(false));

                bindKey(KeyEvent.VK_DOWN, "moveDownArrow",
                                () -> student.setMovingDown(true),
                                () -> student.setMovingDown(false));

                bindKey(KeyEvent.VK_LEFT, "moveLeftArrow",
                                () -> student.setMovingLeft(true),
                                () -> student.setMovingLeft(false));

                bindKey(KeyEvent.VK_RIGHT, "moveRightArrow",
                                () -> student.setMovingRight(true),
                                () -> student.setMovingRight(false));

                // Space = Shoot
                bindKey(KeyEvent.VK_SPACE, "attack",

                                () -> {
                                        if (gameManager.getGameState() == GameState.PLAYING
                                                        && gameManager.isGameStarted()) {

                                                if (!shootingHeld) {
                                                        shootingHeld = true;
                                                        student.setShooting(true);
                                                        lastShotTime = 0;
                                                }
                                        }
                                },

                                () -> {
                                        shootingHeld = false;
                                        student.setShooting(false);
                                        lastShotTime = 0;
                                });

                // R = Restart
                bindKey(KeyEvent.VK_R, "restart",

                                () -> {
                                        if (gameManager.getGameState() != GameState.PLAYING
                                                        && gameManager.isGameStarted()) {

                                                startGame(
                                                                selectedDuration,
                                                                selectedDifficulty);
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

                gameManager.draw(g2, this);

                student.draw(g2, this);

                if (gameManager.isGameStarted()) {

                        hud.draw(
                                        g2,
                                        gameManager.getScore(),
                                        gameManager.getHealth(),
                                        student.getHealth(),
                                        gameManager.getRemainingSeconds(),
                                        student.getX(),
                                        student.getY());

                        hud.drawGameResult(
                                        g2,
                                        gameManager.getGameState(),
                                        gameManager.getScore());
                }

                g2.dispose();
        }
}
