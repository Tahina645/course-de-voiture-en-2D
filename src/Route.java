import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Route {

    private int borderTileWidth =10;
    private int borderTileHeight = 5;
    Color roadColor = new Color(52, 58, 64);
    Color bordureColorRed = new Color(239, 35, 60);
    Color bordureColorWhite = Color.white;
    private Images startImage =  new Images("assets/start/Start.png");
    private Images finishImage = new Images("assets/start/Finish.png");

    // ireto ny height sy width an'ilay road
    private final int width1 = 820;
    private final int height1 = 80;
    private final int positionX1 = 0;
    private final int positionY1 = 100;

    private final int width2 = 80;
    private final int heigth2 = 400;
    private final int positionX2 = 820;
    private final int positionY2 = 100;

    private final int width3 = 820;
    private final int heigth3 = 80;
    private final int positionX3 = 0;
    private final int positionY3 = 420;


    private final int startPositionFlagX = 50;
    private final int startPositionFlagY = 100;

    private final int endPositionFlagX = 50;
    private final int endPositionFlagY =420;


    public void dessinerRoute(Graphics graph, JPanel gamePanel){
        graph.setColor(roadColor);
        graph.fillRect(positionX1, positionY1, width1, height1);
        graph.fillRect(positionX2, positionY2, width2, heigth2);
        graph.fillRect(positionX3, positionY3, width3, heigth3);

        //Je dessine ici les bordures de la route 1
        // haut
        graph.setColor(bordureColorRed);
        for(int i= 0; i< 900; i+= 20){
            graph.fillRect(i, 95, borderTileWidth,borderTileHeight);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 10; i< 900; i+= 20){
            graph.fillRect(i, 95, borderTileWidth,borderTileHeight);
        }
        //bas
        graph.setColor(bordureColorRed);
        for(int i= 0; i< 820; i+= 20){
            graph.fillRect(i, 180, borderTileWidth,borderTileHeight);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 10; i< 820; i+= 20){
            graph.fillRect(i, 180, borderTileWidth,borderTileHeight);
        }

        //route 3
        //haut
        graph.setColor(bordureColorRed);
        for(int i= 0; i< 820; i+= 20){
            graph.fillRect(i, 415, borderTileWidth,borderTileHeight);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 10; i< 820; i+= 20){
            graph.fillRect(i, 415, borderTileWidth,borderTileHeight);
        }

        //bas
        graph.setColor(bordureColorRed);
        for(int i= 0; i< 900; i+= 20){
            graph.fillRect(i, 500, borderTileWidth,borderTileHeight);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 10; i< 900; i+= 20){
            graph.fillRect(i, 500, borderTileWidth,borderTileHeight);
        }

        // ici je dessine les bordures qui sont le mitsangana
        graph.setColor(bordureColorRed);
        //droite
        for(int i = 95;i < 500; i += 20){
            graph.fillRect(900, i, borderTileHeight, borderTileWidth);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 105;i < 500; i += 20){
            graph.fillRect(900, i, borderTileHeight, borderTileWidth);
        }
        //gauche
        graph.setColor(bordureColorRed);
        for(int i = 180;i < 420; i += 20){
            graph.fillRect(815, i, borderTileHeight, borderTileWidth);
        }
        graph.setColor(bordureColorWhite);
        for(int i = 190;i < 420; i += 20){
            graph.fillRect(815, i, borderTileHeight, borderTileWidth);
        }



        //--------------------------------------------Je dessine les flags start et end ici ---------------
        graph.drawImage(startImage.getBufferedImage(), startPositionFlagX, startPositionFlagY, 20,80,gamePanel);
        graph.drawImage(finishImage.getBufferedImage(), endPositionFlagX, endPositionFlagY, 20, 80,gamePanel);

    }


}
