package com.pdv.pedidos.desktop;

import com.pdv.pedidos.desktop.ui.JanelaPedidos;

import javax.swing.SwingUtilities;

public class AplicacaoDesktop {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new JanelaPedidos().exibir();
            }
        });
    }
}
