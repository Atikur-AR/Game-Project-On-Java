
package Game_Project.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.util.function.BiConsumer;

public class StartScreen extends JPanel {

    private JComboBox<String> durationBox;
    private JComboBox<String> difficultyBox;

    public StartScreen(BiConsumer<Integer, String> startAction) {

        setLayout(new GridBagLayout());
        setBackground(new Color(25, 35, 50));

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(35, 48, 65));
        menuPanel.setBorder(new EmptyBorder(35, 55, 35, 55));

        JLabel title = new JLabel("IICT DEFENDER");
        title.setFont(new Font("Arial", Font.BOLD, 38));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Defend Your Building!");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel durationLabel = new JLabel("Select Game Duration");
        styleLabel(durationLabel);

        String[] durations = {
                "1 Minute",
                "3 Minutes",
                "5 Minutes",
                "10 Minutes"
        };

        durationBox = new JComboBox<>(durations);
        durationBox.setSelectedItem("5 Minutes");
        styleComboBox(durationBox);

        JLabel difficultyLabel = new JLabel("Select Difficulty");
        styleLabel(difficultyLabel);

        String[] difficulties = {
                "Easy",
                "Normal",
                "Hard"
        };

        difficultyBox = new JComboBox<>(difficulties);
        difficultyBox.setSelectedItem("Normal");
        styleComboBox(difficultyBox);

        JButton startButton = new JButton("START GAME");

        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(new Color(34, 139, 80));
        startButton.setFocusPainted(false);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setMaximumSize(new Dimension(250, 50));

        startButton.addActionListener(e -> {

            int duration = getSelectedDuration();

            String difficulty = (String) difficultyBox.getSelectedItem();

            startAction.accept(duration, difficulty);
        });

        menuPanel.add(title);
        menuPanel.add(Box.createVerticalStrut(10));

        menuPanel.add(subtitle);
        menuPanel.add(Box.createVerticalStrut(35));

        menuPanel.add(durationLabel);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(durationBox);
        menuPanel.add(Box.createVerticalStrut(25));

        menuPanel.add(difficultyLabel);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(difficultyBox);
        menuPanel.add(Box.createVerticalStrut(35));

        menuPanel.add(startButton);

        add(menuPanel);
    }

    private void styleLabel(JLabel label) {

        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void styleComboBox(JComboBox<String> comboBox) {

        comboBox.setFont(new Font("Arial", Font.PLAIN, 17));
        comboBox.setMaximumSize(new Dimension(250, 40));
        comboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private int getSelectedDuration() {

        String selected = (String) durationBox.getSelectedItem();

        switch (selected) {

            case "1 Minute":
                return 60;

            case "3 Minutes":
                return 180;

            case "5 Minutes":
                return 300;

            case "10 Minutes":
                return 600;

            default:
                return 300;
        }
    }
}
