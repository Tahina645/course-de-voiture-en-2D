import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GamePanel extends JPanel implements KeyListener {
    private int player1X, player1Y, player2X, player2Y;
    private double player1Angle = 0; // rotation
    private double player2Angle = 0; // rotation
    private Route route = new Route();
    private SandBackground sand = new SandBackground();
    private SnowBackground snow = new SnowBackground();
    private GrassBackground grass = new GrassBackground();
    private Color sandColor = new Color(243, 213, 181);
    private Color snowColor = new Color(233, 236, 239);
    private Color grassColor = new Color(82, 183, 136);
    private int place;
    private Timer gameTimer;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private int countdown = 4;
    private boolean showCountdown = true;
    private boolean upPressed = false, downPressed = false;
    private boolean leftPressed = false, rightPressed = false;
    private boolean zPressed = false, sPressed = false;
    private boolean qPressed = false, dPressed = false;
    private int finishLineX = 50;
    private int finishLineY = 420;

    public boolean isPlayerInValidZone(int playerX, int playerY) {
        // horizontale haut
        boolean inZone1 = (playerX >= 0 && playerX <= 880) && (playerY >= 100 && playerY <= 160);
        //verticale
        boolean inZone2 = (playerX >= 815 && playerX <= 880) && (playerY >= 100 && playerY <= 470);
        //horizontale
        boolean inZone3 = (playerX >= 0 && playerX <= 880) && (playerY >= 420 && playerY <= 470);
        //
        return inZone1 || inZone2 || inZone3;
    }

    public GamePanel(CardLayout cardLayout, JPanel mainPanel) {
        this.cardLayout = cardLayout;
        this.mainPanel = mainPanel;
        Random random = new Random();
        place = random.nextInt(1, 4);
        setBackground(place == 1 ? sandColor : place == 2 ? snowColor : grassColor);
        setLayout(null);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        addKeyListener(this);

        // Positions initiales des joueurs
        player1X = 10;
        player1Y = 120;
        player2X = 10;
        player2Y = 140;
    }

    public void startCountdown() {
        Timer countdownTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (countdown == 0) {
                    ((Timer) e.getSource()).stop();
                    showCountdown = false;
                    startGameLoop();
                } else {
                    countdown--;
                    repaint();
                }
            }
        });
        countdownTimer.start();
    }

    private void startGameLoop() {
        gameTimer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Logique du jeu pour les joueurs 1 et 2
                if (upPressed) {
                    int newPlayer1X = player1X + (int) (Math.cos(Math.toRadians(player1Angle)) * 5);
                    int newPlayer1Y = player1Y + (int) (Math.sin(Math.toRadians(player1Angle)) * 5);
                    if (isPlayerInValidZone(newPlayer1X, newPlayer1Y)) {
                        player1X = newPlayer1X;
                        player1Y = newPlayer1Y;
                    }
                }
                if (downPressed) {
                    int newPlayer1X = player1X - (int) (Math.cos(Math.toRadians(player1Angle)) * 5);
                    int newPlayer1Y = player1Y - (int) (Math.sin(Math.toRadians(player1Angle)) * 5);
                    if (isPlayerInValidZone(newPlayer1X, newPlayer1Y)) {
                        player1X = newPlayer1X;
                        player1Y = newPlayer1Y;
                    }
                }
                if (leftPressed) {
                    player1Angle -= 4.5; // Tourner à gauche
                }
                if (rightPressed) {
                    player1Angle += 4.5; // Tourner à droite
                }

                if (zPressed) {
                    int newPlayer2X = player2X + (int) (Math.cos(Math.toRadians(player2Angle)) * 5);
                    int newPlayer2Y = player2Y + (int) (Math.sin(Math.toRadians(player2Angle)) * 5);
                    if (isPlayerInValidZone(newPlayer2X, newPlayer2Y)) {
                        player2X = newPlayer2X;
                        player2Y = newPlayer2Y;
                    }
                }
                if (sPressed) {
                    int newPlayer2X = player2X - (int) (Math.cos(Math.toRadians(player2Angle)) * 5);
                    int newPlayer2Y = player2Y - (int) (Math.sin(Math.toRadians(player2Angle)) * 5);
                    if (isPlayerInValidZone(newPlayer2X, newPlayer2Y)) {
                        player2X = newPlayer2X;
                        player2Y = newPlayer2Y;
                    }
                }
                if (qPressed) {
                    player2Angle -= 4.5; // Tourner à gauche
                }
                if (dPressed) {
                    player2Angle += 4.5; // Tourner à droite
                }
                checkWinner();
                repaint();
            }
        });
        gameTimer.start();
    }
    private void checkWinner() {
        if (player1Y >= finishLineY && player1X <= finishLineX && player2Y >= finishLineY && player2X <= finishLineX){
            gameTimer.stop();
            showWinner("Egalité !");
        }
        if (player1Y >= finishLineY && player1X <= finishLineX) {
            gameTimer.stop();
            showWinner("Player 1 wins !");
        } else if (player2Y >= finishLineY && player2X <= finishLineX) {
            gameTimer.stop();
            showWinner("Player 2 wins !");
        }
    }

    private void showWinner(String message) {
        JOptionPane.showMessageDialog(this, message, "Course finie", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void paintComponent(Graphics graph) {
        super.paintComponent(graph);
        if (place == 1) {
            sand.dessinerCompSable(graph, this);
        } else if (place == 2) {
            snow.dessinerSnow(graph, this);
        } else if (place == 3) {
            grass.dessinerGrass(graph, this);
        }
        route.dessinerRoute(graph, this);

        Graphics2D g2d = (Graphics2D) graph;

        // Dessiner les voitures avec les rotations (réduites pour tenir sur la route)
        g2d.rotate(Math.toRadians(player1Angle), player1X + 25/2, player1Y + 15/2); // Ajusté pour la taille réduite
        g2d.drawImage(new ImageIcon("assets/car/car.png").getImage(), player1X, player1Y, 25, 15, this); // Taille réduite
        g2d.rotate(-Math.toRadians(player1Angle), player1X + 25/2, player1Y + 15/2); // Réinitialiser la rotation

        g2d.rotate(Math.toRadians(player2Angle), player2X + 25/2, player2Y + 15/2); // Ajusté pour la taille réduite
        g2d.drawImage(new ImageIcon("assets/car/car_1_01.png").getImage(), player2X, player2Y, 25, 15, this); // Taille réduite
        g2d.rotate(-Math.toRadians(player2Angle), player2X + 25/2, player2Y + 15/2); // Réinitialiser la rotation

        if (showCountdown) {
            graph.setFont(new Font("Serif", Font.BOLD, 48));
            graph.drawString(String.valueOf(countdown), getWidth() / 2, getHeight() / 2);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Logique pour enregistrer les touches enfoncées
        if (key == KeyEvent.VK_UP) {
            upPressed = true;
        }
        if (key == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }

        if (key == KeyEvent.VK_Z) {
            zPressed = true;
        }
        if (key == KeyEvent.VK_S) {
            sPressed = true;
        }
        if (key == KeyEvent.VK_Q) {
            qPressed = true;
        }
        if (key == KeyEvent.VK_D) {
            dPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        // Logique pour enregistrer les touches relâchées
        if (key == KeyEvent.VK_UP) {
            upPressed = false;
        }
        if (key == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }

        if (key == KeyEvent.VK_Z) {
            zPressed = false;
        }
        if (key == KeyEvent.VK_S) {
            sPressed = false;
        }
        if (key == KeyEvent.VK_Q) {
            qPressed = false;
        }
        if (key == KeyEvent.VK_D) {
            dPressed = false;
        }
    }

    public void requestFocusForGame() {
        setFocusable(true);
        requestFocusInWindow();
    }
}