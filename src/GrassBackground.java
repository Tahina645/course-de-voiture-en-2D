import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

public class GrassBackground {
    private Images tree1 = new Images("assets/decorGrass/tree1.png");
    private Images tree2 = new Images("assets/decorGrass/tree2.png");
    private Images tree3 = new Images("assets/decorGrass/tree3.png");
    private Images building = new Images("assets/decorGrass/Decor_Building.png");
    private Images pavillon = new Images("assets/decorGrass/Pavilion.png");
    private Images tree4 = new Images("assets/decorGrass/tree4.png");


    private double wavePhase = 0; // Phase pour le mouvement sinusoïdal
    private Timer timer;

    public GrassBackground() {
        // Animation de la rivière
        timer = new Timer(30, e -> {
            wavePhase += 0.1; // Incrément de phase pour animer les vagues
            if (wavePhase > 2 * Math.PI) wavePhase = 0;
        });
        timer.start();
    }

    public void dessinerGrass(Graphics g, JPanel panel) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int panelWidth = Frame.FWIDTH;
        int panelHeight = Frame.FHEIGHT;

        // Dessiner l'herbe
        dessinerHerbe(g2d, panelWidth, panelHeight);

        // Dessiner la rivière
        dessinerRiviere(g2d);

        // Dessiner les arbres
        drawTrees(g, panel);
    }

    private void dessinerHerbe(Graphics2D g2d, int panelWidth, int panelHeight) {
        // Petits traits pour l'herbe
        g2d.setColor(new Color(100, 160, 90)); // Vert plus foncé
        for (int x = 0; x < panelWidth; x += 10) { // Espacement horizontal
            for (int y = 0; y < panelHeight; y += 10) { // Espacement vertical
                int x1 = x + (int) (Math.random() * 4 - 2); // Légère variation aléatoire
                int y1 = y + (int) (Math.random() * 4 - 2);
                g2d.drawLine(x1, y1, x1, y1 + 3); // Petit trait vertical
            }
        }
    }

    private void dessinerRiviere(Graphics2D g2d) {
        int x = 200;
        int y = 200;
        int width = 400;
        int height = 200;

        g2d.setColor(new Color(70, 130, 180)); // Bleu de la rivière

        // Rivière avec coins arrondis
        RoundRectangle2D river = new RoundRectangle2D.Double(x, y, width, height, 50, 50);
        g2d.fill(river);

        // Dessiner les lignes blanches ondulées dans la rivière

    }


    private void drawTrees(Graphics g, JPanel panel) {
        g.drawImage(tree1.getBufferedImage(), 140, 300, 60, 80, panel);
        g.drawImage(tree2.getBufferedImage(), 150, 200, 60, 80, panel);
        g.drawImage(tree3.getBufferedImage(), 600, 200, 60, 60, panel);
        g.drawImage(tree4.getBufferedImage(), 600, 350, 60, 60, panel);


        g.drawImage(building.getBufferedImage(), 0, 0, 60, 60, panel);
        g.drawImage(pavillon.getBufferedImage(), Frame.FWIDTH / 2 - 30, 0, 60, 60, panel);
    }
}
