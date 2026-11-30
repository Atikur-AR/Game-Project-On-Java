package Game_Project;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.KeyStroke;

public class GamePanel extends JPanel {

    private Image background;
    private IICT iict;
    private Student student;

    private final int GAME_WIDTH = 1000;
    private final int GAME_HEIGHT = 560;

    private Timer gameTimer;

    public GamePanel() {

        ImageIcon icon = new ImageIcon("E:\\Atikur\\Java\\Game_Project\\Images\\Background.png");
        background = icon.getImage();

        iict = new IICT();
        student = new Student();

        iict.setPosition(306, 14);
        student.setPosition(450, 120);

        student.setGameBounds(GAME_WIDTH, GAME_HEIGHT);

        setFocusable(true);

        setupMovementKeys();

        gameTimer = new Timer(16, e -> {
            student.update();
            repaint();
        });

        gameTimer.start();
    }

    private void setupMovementKeys() {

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

    private void bindKey(int keyCode, String name,
            Runnable pressedAction,
            Runnable releasedAction) {

        String pressedKey = name + "Pressed";
        String releasedKey = name + "Released";

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(keyCode, 0, false),
                pressedKey);

        getActionMap().put(pressedKey, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pressedAction.run();
            }
        });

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
        student.draw(g2, this);

        g2.dispose();
    }
}
