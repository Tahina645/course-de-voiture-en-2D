import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.Random;

public class SnowBackground  {
    private static final int tile = 80;
    private Images house1 = new Images("assets/decorSnow/house1.png");
    private Images house2 = new Images("assets/decorSnow/house2.png");
    private Images house3 = new Images("assets/decorSnow/house3.png");
    private Images light = new Images("assets/decorSnow/light.png");
    private Images snowman1 = new Images("assets/decorSnow/snowman1.png");
    private Images snowman2 = new Images("assets/decorSnow/snowman2.png");
    private Images snowman3 = new Images("assets/decorSnow/snowman3.png");
    private Images snowman4 = new Images("assets/decorSnow/snowman4.png");
    private Images pont = new Images("assets/decorSnow/pont.png");
    private Images tree = new Images("assets/decorSnow/tree.png");
    private ArrayList<SnowParticle> snowParticles = new ArrayList<>();

    public SnowBackground() {
        for (int i = 0; i < 100; i++) {
            snowParticles.add(new SnowParticle());
        }
    }

    public void dessinerSnow(Graphics g, JPanel main){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawWaterPatch(g2d);

        // Dessin des décorations
        g.drawImage(house1.getBufferedImage(), 0, 0, tile, 70, main);
        g.drawImage(house2.getBufferedImage(), (Frame.FWIDTH / 2) - 25, 0, tile, tile, main);
        g.drawImage(house3.getBufferedImage(), (Frame.FWIDTH - tile) - 10, 0, tile, tile, main);
        g.drawImage(tree.getBufferedImage(), Frame.FWIDTH / 2 - 250, Frame.FHEIGHT / 2 - 20, 60, 70, main);
        g.drawImage(snowman1.getBufferedImage(), (Frame.FWIDTH / 2) - 200, Frame.FHEIGHT / 2, 50, 60, main);
        g.drawImage(snowman2.getBufferedImage(), (Frame.FWIDTH / 2) + 200, Frame.FHEIGHT / 2 - 50, 50, 60, main);

        // Dessin des particules de neige
        for (SnowParticle particle : snowParticles) {
            particle.update();
            particle.draw(g2d);
        }
    }

    private void drawWaterPatch(Graphics2D g2d) {
        // Position et taille de la flaque centrale
        int centerX = Frame.FWIDTH / 2 - 150;
        int centerY = Frame.FHEIGHT / 2 - 27;

        g2d.setColor(new Color(190, 225, 240));
        Path2D water = new Path2D.Double();
        water.moveTo(centerX, centerY);
        water.curveTo(centerX + 150, centerY - 80, centerX + 300, centerY - 80, centerX + 350, centerY + 70);
        water.curveTo(centerX + 300, centerY + 150, centerX + 50, centerY + 150, centerX, centerY);
        g2d.fill(water);

        g2d.setColor(new Color(230, 245, 255, 70)); // Couleur translucide
        g2d.fill(new Ellipse2D.Double(centerX + 50, centerY + 40, 200, 70));
    }

    private class SnowParticle {
        int x, y, size;
        Random random = new Random();

        SnowParticle() {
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
            g2d.setColor(new Color(255, 255, 255));
            g2d.fillOval(x, y, size, size);
        }
    }
}
