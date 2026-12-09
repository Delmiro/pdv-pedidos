package com.pdv.pedidos.desktop;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AplicacaoDesktop {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame janela = new JFrame("PDV Pedidos");
                janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                janela.setSize(480, 320);
                janela.setLocationRelativeTo(null);
                janela.setVisible(true);
            }
        });
    }
}