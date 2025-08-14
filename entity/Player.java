package entity;

import main.KeyHandler;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Player extends Entity {
    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
    }

    public void setDefaultValues() {
        x = 100;
        y = 100;
        speed = 4;


    }

    public void getPlayerImage() {
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up1.png"));

            
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        if(keyH.upPressed == true) {
            y -= speed;
        }
        if(keyH.downPressed == true) {
            y += speed;
        }
        if(keyH.leftPressed == true) {
            x -= speed;
        }
        if(keyH.rightPressed == true) {
            x += speed;
        }
    }

    public void draw(Graphics2D g2){
        g2.setColor(Color.YELLOW);
        g2.fillOval(x, y, gp.tileSize, gp.tileSize);

    }
}
