package br.com.erickfreire.linhasdiagonal;

import javax.swing.JFrame;

public class LinhasDiagonalTeste {
	
	public static void main(String[] args) {
        JFrame frame = new JFrame("Projeto Linhas");
        LinhasDiagonal painel = new LinhasDiagonal();
        frame.add(painel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}
