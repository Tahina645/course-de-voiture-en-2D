import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.Random;

public class SandBackground {
    private Images coquillage = new Images("assets/decor/coquillage.png");
    private Images coconut1 = new Images("assets/decor/beachTree.png");
    private Images coconut2 = new Images("assets/decor/beachTree1.png");
    private Images buisson = new Images("assets/decor/buisson2.png");
    private Images tribune = new Images("assets/object/tribune_full.png");
    private ArrayList<SandParticle> sandParticles = new ArrayList<>();

    public SandBackground() {
        for (int i = 0; i < 100; i++) {
            sandParticles.add(new SandParticle());
        }
    }

    public void dessinerCompSable(Graphics graph, JPanel panel) {
        Graphics2D g2d = (Graphics2D) graph;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int panelWidth = Frame.FWIDTH;
        int panelHeight = Frame.FHEIGHT;

        int centerX = panelWidth / 2;
        int centerY = (panelHeight / 2) + 15;

        // Dessiner la flaque d'eau
        dessinerFlaque(g2d, centerX, centerY);

        // Dessiner les décorations
        graph.drawImage(coquillage.getBufferedImage(), centerX - 200, centerY, 50, 50, panel);
        graph.drawImage(coconut1.getBufferedImage(), centerX - 260, centerY + 20, 90, 90, panel);
        graph.drawImage(coconut2.getBufferedImage(), centerX + 200, centerY, 90, 90, panel);
        graph.drawImage(coconut2.getBufferedImage(), centerX + 200, centerY - 100, 90, 90, panel);
        graph.drawImage(tribune.getBufferedImage(), 0, 0, 150, 50, panel);
        graph.drawImage(tribune.getBufferedImage(), Frame.FWIDTH - 150, 0, 150, 50, panel);

        // Dessiner les particules de sable
        for (SandParticle particle : sandParticles) {
            particle.update();
            particle.draw(g2d);
        }
    }

    private void dessinerFlaque(Graphics2D g2d, int centerX, int centerY) {
        // Définir la couleur de la flaque (bleu clair)
        g2d.setColor(new Color(72, 202, 228));

        // Dessiner une flaque centrée
        Path2D puddle = new Path2D.Double();
        puddle.moveTo(centerX - 150, centerY); // Point de départ à gauche
        puddle.curveTo(centerX - 100, centerY - 100, centerX + 100, centerY - 100, centerX + 150, centerY); // Courbe supérieure
        puddle.curveTo(centerX + 200, centerY + 100, centerX - 100, centerY + 100, centerX - 150, centerY); // Courbe inférieure
        g2d.fill(puddle);

        // Ajouter des reflets pour plus de réalisme
        g2d.setColor(new Color(200, 250, 255, 120)); // Couleur semi-transparente
        g2d.fill(new Ellipse2D.Double(centerX - 80, centerY - 30, 60, 40)); // Petit reflet
        g2d.fill(new Ellipse2D.Double(centerX, centerY + 10, 80, 50)); // Grand reflet

        // Ajouter un contour subtil
        g2d.setColor(new Color(48, 150, 200)); // Contour bleu foncé
        g2d.draw(puddle);
    }

    private class SandParticle {
        int x, y, size;
        Random random = new Random();

        SandParticle() {
            x = random.nextInt(Frame.FWIDTH);
            y = random.nextInt(Frame.FHEIGHT);
            size = random.nextInt(5) + 2;
        }

        void update() {
            y += size / 2;
            if (y > Frame.FHEIGHT) {
                y = 0;
                x = random.nextInt(Frame.FWIDTH);
            }
        }

        void draw(Graphics2D g2d) {
            g2d.setColor(new Color(210, 180, 140));
            g2d.fillOval(x, y, size, size);
        }
    }
}
