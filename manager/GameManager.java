
package Game_Project.manager;

import Game_Project.character.Enemy;
import Game_Project.character.Projectile;
import Game_Project.character.Student;

import Game_Project.environment.IICT;
import Game_Project.environment.Path;

import Game_Project.ui.GameState;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.image.ImageObserver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class GameManager {

        private IICT iict;

        private Path leftPath;
        private Path rightPath;

        private ArrayList<Enemy> enemies;
        private ArrayList<Projectile> projectiles;

        private Set<Enemy> enemiesThatHitStudent;

        private int score = 0;

        private GameState gameState = GameState.PLAYING;

        private int durationSeconds;

        private String difficulty = "Normal";

        private long startTime;
        private long lastSpawnTime;

        private boolean gameStarted = false;
        private boolean nextEnemyFromLeft = true;

        private static final int MAX_ENEMIES = 20;

        public GameManager() {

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

                iict = new IICT();
                iict.setPosition(306, 14);

                enemies = new ArrayList<>();
                projectiles = new ArrayList<>();

                enemiesThatHitStudent = new HashSet<>();
        }

        public void startGame(int durationSeconds, String difficulty) {

                restart();

                this.durationSeconds = durationSeconds;
                this.difficulty = difficulty;

                startTime = System.nanoTime();
                lastSpawnTime = 0;

                gameStarted = true;
        }

        public void addProjectile(Projectile projectile) {

                if (gameState == GameState.PLAYING && gameStarted) {
                        projectiles.add(projectile);
                }
        }

        private double getProgress() {

                if (!gameStarted || durationSeconds <= 0) {
                        return 0;
                }

                double elapsed = (System.nanoTime() - startTime) / 1_000_000_000.0;

                return Math.min(1.0, elapsed / durationSeconds);
        }

        private long getSpawnDelay() {

                double progress = getProgress();

                long delay;

                if (progress < 0.30) {
                        delay = 1_200_000_000L;
                } else if (progress < 0.70) {
                        delay = 800_000_000L;
                } else {
                        delay = 500_000_000L;
                }

                if (difficulty.equals("Easy")) {
                        delay = (long) (delay * 1.3);
                } else if (difficulty.equals("Hard")) {
                        delay = (long) (delay * 0.7);
                }

                return delay;
        }

        private double getEnemySpeed() {

                double progress = getProgress();

                double speed;

                if (progress < 0.30) {
                        speed = 1.0;
                } else if (progress < 0.70) {
                        speed = 1.5;
                } else {
                        speed = 2.0;
                }

                if (difficulty.equals("Easy")) {
                        speed *= 0.8;
                } else if (difficulty.equals("Hard")) {
                        speed *= 1.3;
                }

                return speed;
        }

        private void spawnEnemy() {

                if (enemies.size() >= MAX_ENEMIES) {
                        return;
                }

                Enemy enemy;

                if (nextEnemyFromLeft) {
                        enemy = new Enemy(leftPath, getEnemySpeed());
                } else {
                        enemy = new Enemy(rightPath, getEnemySpeed());
                }

                enemies.add(enemy);

                nextEnemyFromLeft = !nextEnemyFromLeft;
        }

        public void update(Student student) {

                if (gameState != GameState.PLAYING || !gameStarted) {
                        return;
                }

                long currentTime = System.nanoTime();

                // Check remaining time
                if (getProgress() >= 1.0) {

                        gameState = GameState.WIN;
                        return;
                }

                // Continuous enemy spawning
                if (currentTime - lastSpawnTime >= getSpawnDelay()) {

                        spawnEnemy();

                        lastSpawnTime = currentTime;
                }

                // Update enemies
                Iterator<Enemy> enemyIterator = enemies.iterator();

                while (enemyIterator.hasNext()) {

                        Enemy enemy = enemyIterator.next();

                        enemy.setSpeed(getEnemySpeed());
                        enemy.update();

                        // Student collision
                        if (!enemiesThatHitStudent.contains(enemy) &&
                                        enemy.getBounds().intersects(student.getBounds())) {

                                student.takeDamage(10);

                                enemiesThatHitStudent.add(enemy);
                        }

                        // Building reached
                        if (enemy.hasReachedDestination()) {

                                iict.takeDamage(20);

                                enemiesThatHitStudent.remove(enemy);

                                enemyIterator.remove();
                        }
                }

                // Update projectiles
                Iterator<Projectile> projectileIterator = projectiles.iterator();

                while (projectileIterator.hasNext()) {

                        Projectile projectile = projectileIterator.next();

                        projectile.update();

                        if (!projectile.isActive()) {
                                projectileIterator.remove();
                                continue;
                        }

                        Iterator<Enemy> iterator = enemies.iterator();

                        while (iterator.hasNext()) {

                                Enemy enemy = iterator.next();

                                if (projectile.getBounds().intersects(enemy.getBounds())) {

                                        projectile.deactivate();

                                        score += 10;

                                        enemiesThatHitStudent.remove(enemy);

                                        iterator.remove();

                                        break;
                                }
                        }

                        if (!projectile.isActive()) {
                                projectileIterator.remove();
                        }
                }

                // Game Over
                if (iict.getHealth() <= 0 || student.getHealth() <= 0) {
                        gameState = GameState.GAME_OVER;
                }
        }

        public void draw(Graphics g, ImageObserver observer) {

                iict.draw(g, observer);

                for (Enemy enemy : enemies) {
                        enemy.draw(g, observer);
                }

                for (Projectile projectile : projectiles) {
                        projectile.draw(g);
                }
        }

        public void restart() {

                score = 0;

                gameState = GameState.PLAYING;

                enemies.clear();
                projectiles.clear();
                enemiesThatHitStudent.clear();

                iict.resetHealth();

                gameStarted = false;

                startTime = 0;
                lastSpawnTime = 0;

                nextEnemyFromLeft = true;
        }

        public int getRemainingSeconds() {

                if (!gameStarted) {
                        return durationSeconds;
                }

                long elapsed = (System.nanoTime() - startTime) / 1_000_000_000L;

                return Math.max(0, durationSeconds - (int) elapsed);
        }

        public int getScore() {
                return score;
        }

        public int getHealth() {
                return iict.getHealth();
        }

        public GameState getGameState() {
                return gameState;
        }

        public boolean isGameStarted() {
                return gameStarted;
        }
}
