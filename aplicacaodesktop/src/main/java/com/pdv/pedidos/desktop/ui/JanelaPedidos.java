package com.pdv.pedidos.desktop.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class JanelaPedidos extends JFrame {

    private final JTextField campoProduto;
    private final JTextField campoQuantidade;
    private final JTable tabelaPedidos;

    public JanelaPedidos() {
        super("PDV Pedidos");
        campoProduto = new JTextField(20);
        campoQuantidade = new JTextField(8);
        tabelaPedidos = criarTabela();
        configurarJanela();
        montarConteudo();
    }

    public void exibir() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void configurarJanela() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(520, 320));
        setSize(640, 420);
        JComponent conteudo = (JComponent) getContentPane();
        conteudo.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }

    private void montarConteudo() {
        setLayout(new BorderLayout(8, 8));
        add(criarPainelEnvio(), BorderLayout.NORTH);
        add(new JScrollPane(tabelaPedidos), BorderLayout.CENTER);
    }

    private JPanel criarPainelEnvio() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        painel.add(new JLabel("Produto"));
        painel.add(campoProduto);
        painel.add(new JLabel("Quantidade"));
        painel.add(campoQuantidade);
        painel.add(new JButton("Enviar Pedido"));
        return painel;
    }

    private JTable criarTabela() {
        JTable tabela = new JTable(new ModeloTabelaPedidos());
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setReorderingAllowed(false);
        return tabela;
    }

    private static final class ModeloTabelaPedidos extends DefaultTableModel {

        private ModeloTabelaPedidos() {
            super(new String[] {"id", "status"}, 0);
        }

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    }
}
