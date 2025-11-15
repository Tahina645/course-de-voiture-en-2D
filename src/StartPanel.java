import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class StartPanel extends JPanel {
    Images logo = new Images("assets/courses-logo.png");
    ImageIcon imageIcon = new ImageIcon("assets/play.png");
    Image scaled = imageIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(45, 106, 79));
        for (int i = 0; i <= Frame.FWIDTH; i += 400) {
            g.fillRect(i, 0, 200, Frame.FHEIGHT);
        }
        try {
            BufferedImage imageLogo = ImageIO.read(new File(logo.getImagePath()));
            g.drawImage(imageLogo, (Frame.FWIDTH / 2) - 100, 200, 200, 150, this);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        g.setColor(new Color(13, 40, 24));
        g.fillRoundRect((Frame.FWIDTH / 2) - 50, (Frame.FHEIGHT - 200), 100, 50, 20, 20);
    }

    StartPanel(CardLayout cardLayout, JPanel mainPanel, JButton startButton, JButton quitButton) {
        this.setLayout(null);
        imageIcon = new ImageIcon(scaled);
        startButton.setBorderPainted(false);
        startButton.setFocusPainted(false);
        startButton.setBounds((Frame.FWIDTH / 2) - 50, (Frame.FHEIGHT - 200), 100, 50);
        startButton.setContentAreaFilled(false);
        startButton.setPreferredSize(new Dimension(100, 50));
        startButton.setIcon(imageIcon);
        Font font = new Font("Comic sans ms", Font.PLAIN, 15);
        startButton.setForeground(Color.WHITE);
        startButton.setFont(font);
        startButton.setHorizontalAlignment(SwingConstants.LEFT);
        startButton.setHorizontalTextPosition(SwingConstants.RIGHT);
        this.add(startButton);
        this.setBackground(new Color(27, 67, 50));
        quitButton.setFont(font);
        quitButton.setBounds(460,470, 80, 30);
        this.add(quitButton);
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "gamePanel");
                ((GamePanel) mainPanel.getComponent(1)).startCountdown(); // Démarre le compte à rebours
            }
        });
    }
}
