// Import packages
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Board extends JFrame {

    // Creating the board screen class
    public Board() {

        // Title the window
        super("Connect 4 | Game");

        // Setting up the JPanel
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {

                // Determining the dimensions of the board
                int panelWidth = getWidth();
                int panelHeight = getHeight();
                int x = (panelWidth - 860) / 2;
                int y = (panelHeight - 760) / 2;

                g.setColor(Colours.mainColour);
                g.fillRect(x, y, 860, 740);

                // Adding the red and yellow tokens to the board
                for (int r = 0; r < 6; r++) {
                    for (int c = 0; c < 7; c++) {

                        if (Game.getInstance().getBoard()[r][c] == 0) {
                            g.setColor(Color.WHITE);
                        } else if (Game.getInstance().getBoard()[r][c] == 1) {
                            g.setColor(Colours.red);
                        } else {
                            g.setColor(Colours.yellow);
                        }

                        g.fillOval(
                            x + 20 * (c + 1) + 100 * c,
                            y + 20 * (r + 1) + 100 * r,
                            100,
                            100
                        );
                    }
                }
            }
        };

        add(panel, BorderLayout.CENTER);

        // Setting up the title from current game state
        JPanel title = new JPanel(new FlowLayout(FlowLayout.CENTER));
        GameState state = Game.getInstance().getState();

        // Display state-specific title text and color
        JLabel statusLabel = new JLabel();
        statusLabel.setFont(new Font("SANS SERIF", Font.BOLD, 80));
        statusLabel.setText(state.getTitleText(Game.getInstance()));
        statusLabel.setForeground(state.getTitleColor(Game.getInstance()));
        title.add(statusLabel);

        if (!state.isGameOver()) {
            // Adding the column selector buttons
            JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 0)
            );

            for (int i = 0; i < 7; i++) {

                int columnNumber = i + 1;

                // Create button builder
                ButtonBuilder buttonBuilder =
                    new GameButtonBuilder("" + (i + 1));

                // Create director
                ButtonDirector director =
                    new ButtonDirector(buttonBuilder);

                // Build the button
                director.makeGameButton(
                    new Font("SANS SERIF", Font.BOLD, 50),
                    Colours.buttonbkgnd,
                    Color.BLACK,
                    new Dimension(100, 80)
                );

                // Get the button
                JButton button = buttonBuilder.getButton();

                button.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        Game.getInstance().setColumnNumber(columnNumber);
                        dispose();
                    }
                });

                buttonPanel.add(button);
            }

            add(buttonPanel, BorderLayout.SOUTH);
        } else {
            // Adding the exit button
            exitButton(50);
        }

        // Adding the title to the JFrame
        add(title, BorderLayout.NORTH);
    }

    // Add exit button
    private void exitButton(int size) {

        // Create button builder
        ButtonBuilder buttonBuilder =
            new GameButtonBuilder("EXIT");

        // Create director
        ButtonDirector director =
            new ButtonDirector(buttonBuilder);

        // Build the button
        director.makeGameButton(
            new Font("SANS SERIF", Font.BOLD, size),
            Colours.buttonbkgnd,
            Colours.mainColour,
            new Dimension(100, 80)
        );

        // Get the button
        JButton button = buttonBuilder.getButton();

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Return to the main menu using Facade
                GameFacade gameFacade = new GameFacade();
                gameFacade.showHome(Board.this);
            }
        });

        add(button, BorderLayout.SOUTH);
    }
}