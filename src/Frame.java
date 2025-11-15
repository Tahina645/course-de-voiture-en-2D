import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.System.exit;

public class Frame extends JFrame {
    public static final int FHEIGHT = 600;
    public static final int FWIDTH = 1000;
    private JButton startButton = new JButton("Start");
    private JButton quitButton = new JButton("Quit");

    public Frame() {
        setTitle("Mini Car Game");
        setSize(FWIDTH, FHEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);
        //GamePanel gamePanel = new GamePanel();

        GamePanel gamePanel = new GamePanel(cardLayout, mainPanel);

        StartPanel startPanel = new StartPanel(cardLayout, mainPanel, startButton, quitButton);
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "gamePanel");
                gamePanel.requestFocusForGame();
            }
        });
        quitButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                exit(1);
            }
        });
        mainPanel.add(startPanel, "startPanel");
        mainPanel.add(gamePanel, "gamePanel");
        add(mainPanel);



        // Ajout du KeyListener au GamePanel
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();
        gamePanel.addKeyListener(gamePanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Frame();
    }
}
