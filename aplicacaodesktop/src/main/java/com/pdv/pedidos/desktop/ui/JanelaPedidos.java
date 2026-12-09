package com.pdv.pedidos.desktop.ui;

import com.pdv.pedidos.desktop.client.ClientePedidos;
import com.pdv.pedidos.desktop.model.PedidoEnvio;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.UUID;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class JanelaPedidos extends JFrame {

    static final String STATUS_INICIAL = "ENVIADO, AGUARDANDO PROCESSO";

    private final JTextField campoProduto;
    private final JTextField campoQuantidade;
    private final JTable tabelaPedidos;
    private final ClientePedidos clientePedidos;
    private final MonitorStatus monitorStatus;

    public JanelaPedidos() {
        super("PDV Pedidos");
        campoProduto = new JTextField(20);
        campoQuantidade = new JTextField(8);
        tabelaPedidos = criarTabela();
        clientePedidos = new ClientePedidos();
        monitorStatus = new MonitorStatus(clientePedidos, this);
        configurarJanela();
        montarConteudo();
    }

    public void exibir() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void registrarEnvioAceito(PedidoEnvio pedido) {
        modelo().addRow(new Object[] {pedido.getId().toString(), STATUS_INICIAL});
        monitorStatus.acompanhar(pedido.getId());
    }

    void atualizarStatus(UUID id, String status) {
        modelo().atualizar(id.toString(), status);
    }

    private ModeloTabelaPedidos modelo() {
        return (ModeloTabelaPedidos) tabelaPedidos.getModel();
    }

    void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "PDV Pedidos", JOptionPane.WARNING_MESSAGE);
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
        painel.add(criarBotaoEnviar());
        return painel;
    }

    private JButton criarBotaoEnviar() {
        JButton botao = new JButton("Enviar Pedido");
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                enviarPedido();
            }
        });
        return botao;
    }

    private void enviarPedido() {
        PedidoEnvio pedido = criarPedido();
        if (pedido == null) {
            return;
        }
        new EnvioPedidoWorker(clientePedidos, pedido, this).execute();
    }

    private PedidoEnvio criarPedido() {
        String produto = campoProduto.getText().trim();
        if (produto.isEmpty()) {
            mostrarErro("produto nao pode ser vazio");
            return null;
        }
        int quantidade = lerQuantidade();
        if (quantidade < 1) {
            return null;
        }
        return new PedidoEnvio(UUID.randomUUID(), produto, quantidade, LocalDateTime.now());
    }

    private int lerQuantidade() {
        try {
            int quantidade = Integer.parseInt(campoQuantidade.getText().trim());
            if (quantidade < 1) {
                mostrarErro("quantidade deve ser maior que zero");
                return 0;
            }
            return quantidade;
        } catch (NumberFormatException ex) {
            mostrarErro("quantidade deve ser maior que zero");
            return 0;
        }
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

        void atualizar(String id, String status) {
            for (int linha = 0; linha < getRowCount(); linha++) {
                if (id.equals(String.valueOf(getValueAt(linha, 0)))) {
                    setValueAt(status, linha, 1);
                    return;
                }
            }
        }
    }
}
