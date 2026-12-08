package interfaceGrafica.Janelas.JanelaCliente;

import interfaceGrafica.Janelas.JanelaCliente.CadastrarCliente;

import modelo.Cliente;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

/*
    A Janela de Clientes precisa de:
        - Botão para cadastrar cliente
        - Botão para visualizar clientes cadastrados (gera lista de clientes cadastrados) para consulta
*/

public class PainelCliente extends JPanel {
    // botaoCadastrarCliente -> Recebe Nome, Telefone, Email e gera um ID único para o cliente
    // botaoVisualizarClientes -> Gera uma lista de clientes cadastrados, com ID, Nome, Telefone e Email
    JButton botaoCadastrarCliente = new JButton("Cadastrar Cliente");
    JButton botaoVisualizarClientes = new JButton("Visualizar Clientes");

    JTextField campoNome = new JTextField();
    JTextField campoTelefone = new JTextField();
    JTextField campoEmail = new JTextField();

    JLabel rotuloNome = new JLabel("Nome:");
    JLabel rotuloTelefone = new JLabel("Telefone:");
    JLabel rotuloEmail = new JLabel("Email:");

    public PainelCliente() {
        this.setLayout(null);
        botaoCadastrarCliente.setBounds(100, 100, 200, 50);
        botaoVisualizarClientes.setBounds(100, 200, 200, 50);
        this.add(botaoCadastrarCliente);
        this.add(botaoVisualizarClientes);

        botaoCadastrarCliente.addActionListener(e -> {
            CadastrarCliente cadastrarCliente = new CadastrarCliente();
            cadastrarCliente.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(cadastrarCliente);
            this.revalidate();
            this.repaint();
        });

        botaoVisualizarClientes.addActionListener(e -> {
            // Lógica para visualizar clientes
        });

    }
}
