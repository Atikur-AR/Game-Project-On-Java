package Game_Project;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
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

        private IICT iict;
        private Student student;

        private final int GAME_WIDTH = 1000;
        private final int GAME_HEIGHT = 560;

        private Timer gameTimer;

        // Constructor
        public GamePanel() {

                ImageIcon icon = new ImageIcon(
                                "E:\\Atikur\\Java\\Game_Project\\Images\\Background.png");

                background = icon.getImage();

                iict = new IICT();
                student = new Student();

                // Initial Position
                iict.setPosition(306, 14);
                student.setPosition(450, 120);

                // Set Student Boundary
                student.setGameBounds(GAME_WIDTH, GAME_HEIGHT);

                // Keyboard Input
                setFocusable(true);

                setupMovementKeys();

                // Game Loop
                gameTimer = new Timer(16, e -> {

                        student.update();

                        repaint();
                });

                gameTimer.start();
        }

        // Setup Movement Keys
        private void setupMovementKeys() {

                // W, A, S, D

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
        }

        // Reusable Key Binding Method
        private void bindKey(
                        int keyCode,
                        String name,
                        Runnable pressedAction,
                        Runnable releasedAction) {

                String pressedKey = name + "Pressed";
                String releasedKey = name + "Released";

                // Key Press Binding
                getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                                KeyStroke.getKeyStroke(keyCode, 0, false),
                                pressedKey);

                getActionMap().put(pressedKey, new AbstractAction() {

                        @Override
                        public void actionPerformed(ActionEvent e) {

                                pressedAction.run();
                        }
                });

                // Key Release Binding
                getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                                KeyStroke.getKeyStroke(keyCode, 0, true),
                                releasedKey);

                getActionMap().put(releasedKey, new AbstractAction() {

                        @Override
                        public void actionPerformed(ActionEvent e) {

                                releasedAction.run();
                        }
                });
        }

        // Draw Game
        @Override
        protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                // Draw Background
                g.drawImage(
                                background,
                                0,
                                0,
                                getWidth(),
                                getHeight(),
                                this);

                // Create Graphics2D
                Graphics2D g2 = (Graphics2D) g.create();

                // Calculate Scaling
                double scaleX = (double) getWidth() / GAME_WIDTH;
                double scaleY = (double) getHeight() / GAME_HEIGHT;

                g2.scale(scaleX, scaleY);

                // Draw Objects
                iict.draw(g2, this);

                student.draw(g2, this);

                // Dispose Graphics
                g2.dispose();
        }
}
