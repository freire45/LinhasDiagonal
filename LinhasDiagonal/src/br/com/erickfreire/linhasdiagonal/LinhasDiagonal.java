package br.com.erickfreire.linhasdiagonal;

import java.awt.*;
import javax.swing.*;

public class LinhasDiagonal extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int largura = getWidth();
        int altura = getHeight();
        int passos = 15; 


        int x1 = 0;
        int y1 = 0;


        int passoHorizontal = largura / passos;
        int passoVertical = altura / passos;


        for (int i = 0; i <= passos; i++) {
            int x2 = i * passoHorizontal;       
            int y2 = altura - (i * passoVertical); 
            g.drawLine(x1, y1, x2, y2);
        }
    }

    
}

