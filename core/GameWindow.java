
package Game_Project.core;

import Game_Project.ui.StartScreen;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.CardLayout;

public class GameWindow extends JFrame {

    private CardLayout cardLayout;

    private JPanel mainPanel;

    private GamePanel gamePanel;

    public GameWindow() {

        setTitle("IICT Defender");

        setSize(1000, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        cardLayout = new CardLayout();

        mainPanel = new JPanel(cardLayout);

        gamePanel = new GamePanel();

        StartScreen startScreen = new StartScreen(
                (duration, difficulty) -> {

                    gamePanel.startGame(duration, difficulty);

                    cardLayout.show(mainPanel, "GAME");

                    gamePanel.requestFocusInWindow();
                });

        mainPanel.add(startScreen, "START");

        mainPanel.add(gamePanel, "GAME");

        add(mainPanel);

        cardLayout.show(mainPanel, "START");

        setVisible(true);
    }
}
