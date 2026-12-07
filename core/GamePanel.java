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

        private ArrayList<Projectile> projectiles = new ArrayList<>();

        private Path leftPath;
        private Path rightPath;

        private final int GAME_WIDTH = 1000;
        private final int GAME_HEIGHT = 560;

        private Timer gameTimer;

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

                enemies = new Enemy[2];

                enemies[0] = new Enemy(leftPath);
                enemies[1] = new Enemy(rightPath);

                iict.setPosition(306, 14);

                student.setPosition(450, 120);

                student.setGameBounds(GAME_WIDTH, GAME_HEIGHT);

                setFocusable(true);

                setupMovementKeys();

                gameTimer = new Timer(16, e -> {

                        student.update();

                        for (Enemy enemy : enemies) {
                                enemy.update();
                        }

                        Iterator<Projectile> iterator = projectiles.iterator();

                        while (iterator.hasNext()) {

                                Projectile projectile = iterator.next();

                                projectile.update();

                                if (!projectile.isActive()) {
                                        iterator.remove();
                                }
                        }

                        repaint();
                });

                gameTimer.start();
        }

        private void drawPathDebug(Graphics2D g2, Path path) {

                g2.setColor(Color.RED);

                for (int i = 0; i < path.getPointCount(); i++) {

                        Point point = path.getPoint(i);

                        g2.fillOval(point.x - 4, point.y - 4, 8, 8);

                        if (i > 0) {

                                Point previous = path.getPoint(i - 1);

                                g2.drawLine(
                                                previous.x,
                                                previous.y,
                                                point.x,
                                                point.y);
                        }
                }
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

                // Attack using Space

                bindKey(
                                KeyEvent.VK_SPACE,
                                "attack",
                                () -> projectiles.add(student.createProjectile()),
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

                iict.draw(g2, this);

                drawPathDebug(g2, leftPath);
                drawPathDebug(g2, rightPath);

                for (Enemy enemy : enemies) {
                        enemy.draw(g2, this);
                }

                for (Projectile projectile : projectiles) {
                        projectile.draw(g2);
                }

                student.draw(g2, this);

                g2.dispose();
        }
}
