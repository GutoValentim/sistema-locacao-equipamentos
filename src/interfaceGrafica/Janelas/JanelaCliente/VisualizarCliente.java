package interfaceGrafica.Janelas.JanelaCliente;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelo.Cliente;
import servico.CadastroClientes;

public class VisualizarCliente extends JPanel {
    public VisualizarCliente(CadastroClientes cadastroClientes) {
        this.setLayout(new BorderLayout(10, 10));

        DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[] {"ID", "Nome", "Telefone", "Email"},
            0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Cliente cliente : cadastroClientes.listarClientes()) {
            modeloTabela.addRow(new Object[] {
                cliente.getIdentificacao(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getEmail()
            });
        }

        this.add(new JLabel("Clientes cadastrados"), BorderLayout.NORTH);
        this.add(new JScrollPane(new JTable(modeloTabela)), BorderLayout.CENTER);
    }
}
