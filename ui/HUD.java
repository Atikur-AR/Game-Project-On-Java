
package Game_Project.ui;

import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.Font;

public class HUD {

    public void draw(
            Graphics2D g,
            int score,
            int buildingHealth,
            int studentHealth,
            int remainingSeconds,
            double studentX,
            double studentY) {

        // Building Health
        drawHealthBar(
                g, 406, 3, 150, 12,
                buildingHealth, 100);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.drawString("IICT", 365, 13);

        // Student Health
        int studentBarX = (int) studentX;
        int studentBarY = Math.max(2, (int) studentY - 16);

        drawHealthBar(
                g, studentBarX, studentBarY,
                60, 8, studentHealth, 100);

        // Information Panel
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRoundRect(810, 10, 180, 85, 12, 12);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 17));

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        String time = String.format(
                "%02d:%02d", minutes, seconds);

        g.drawString("Time: " + time, 825, 38);
        g.drawString("Score: " + score, 825, 65);

        g.setFont(new Font("Arial", Font.PLAIN, 13));
        g.drawString("Survive!", 825, 84);
    }

    private void drawHealthBar(
            Graphics2D g,
            int x,
            int y,
            int width,
            int height,
            int health,
            int maxHealth) {

        g.setColor(Color.DARK_GRAY);
        g.fillRoundRect(x, y, width, height, 5, 5);

        int currentWidth = (int) (width * (Math.max(0, health) / (double) maxHealth));

        if (currentWidth > 0) {

            g.setColor(new Color(34, 197, 94));

            g.fillRoundRect(
                    x, y, currentWidth, height, 5, 5);
        }

        g.setColor(Color.WHITE);
        g.drawRoundRect(x, y, width, height, 5, 5);
    }

    public void drawGameResult(
            Graphics2D g,
            GameState state,
            int score) {

        if (state == GameState.PLAYING) {
            return;
        }

        g.setColor(new Color(0, 0, 0, 190));
        g.fillRect(0, 0, 1000, 560);

        g.setFont(new Font("Arial", Font.BOLD, 48));

        if (state == GameState.WIN) {

            g.setColor(Color.GREEN);
            g.drawString("YOU WIN!", 365, 230);

        } else {

            g.setColor(Color.RED);
            g.drawString("GAME OVER", 340, 230);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));

        g.drawString("Final Score: " + score, 390, 285);

        g.setFont(new Font("Arial", Font.PLAIN, 20));

        g.drawString("Press R to Restart", 390, 340);
    }
}
