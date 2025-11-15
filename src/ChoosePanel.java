import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ChoosePanel extends JPanel {

    Font font = new Font("Comic sans ms", Font.PLAIN, 15);

    ArrayList<JButton> bouton = new ArrayList<>();
    ChoosePanel(CardLayout cardLayout, JPanel mainPanel, JButton sand, JButton grass, JButton snow){

        this.setBackground(new Color(244, 244, 249));
        for (JButton button : bouton){
            changerStyleBouton();
            this.add(button);
        }

    }

    public void changerStyleBouton( ){
        for(int i = 0; i< bouton.size(); i++){
            bouton.get(i).setFocusPainted(false);
            bouton.get(i).setBorderPainted(false);
            bouton.get(i).setContentAreaFilled(false);
            bouton.get(i).setFont(font);
        }

    }
}
