import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class Player implements KeyListener {
    private String carPath;
    private int upKey;
    private int downKey;
    private int leftKey;
    private int rightKey;
    private int positionHaut;
    private int positionGauche;

    public Player(String carPath, int upKey, int downKey, int leftKey, int rightKey) {
        this.carPath = carPath;
        this.upKey = upKey;
        this.downKey = downKey;
        this.leftKey = leftKey;
        this.rightKey = rightKey;
        this.positionHaut = Frame.FHEIGHT - 100; // Initialisation de la position en bas de l'écran
        this.positionGauche = Frame.FWIDTH / 2; // Initialisation de la position au centre de l'écran
    }

    public String getCarPath() {
        return this.carPath;
    }

    public int getPositionHaut() {
        return this.positionHaut;
    }

    public int getPositionGauche() {
        return this.positionGauche;
    }

    public void deplacerHaut() {
        this.positionHaut -= 10; // Déplacement vers le haut
    }

    public void deplacerBas() {
        this.positionHaut += 10; // Déplacement vers le bas
    }

    public void deplacerGauche() {
        this.positionGauche -= 10; // Déplacement vers la gauche
    }

    public void deplacerDroite() {
        this.positionGauche += 10; // Déplacement vers la droite
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == upKey) {
            deplacerHaut();
        } else if (keyCode == downKey) {
            deplacerBas();
        } else if (keyCode == leftKey) {
            deplacerGauche();
        } else if (keyCode == rightKey) {
            deplacerDroite();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Pas besoin de gérer les touches relâchées pour l'instant
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Non utilisé, mais nécessaire pour l'interface
    }
}