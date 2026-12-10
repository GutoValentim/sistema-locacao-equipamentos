package interfaceGrafica.Janelas.JanelaCliente;

import javax.swing.JPanel;
import javax.swing.JButton;

import servico.CadastroClientes;

/*
    A Janela de Clientes precisa de:
        - Botão para cadastrar cliente
        - Botão para visualizar clientes cadastrados (gera lista de clientes cadastrados) para consulta
*/

public class PainelCliente extends JPanel {
    private final CadastroClientes cadastroClientes;
    // botaoCadastrarCliente -> Recebe Nome, Telefone, Email e gera um ID único para o cliente
    // botaoVisualizarClientes -> Gera uma lista de clientes cadastrados, com ID, Nome, Telefone e Email
    JButton botaoCadastrarCliente = new JButton("Cadastrar Cliente");
    JButton botaoVisualizarClientes = new JButton("Visualizar Clientes");

    public PainelCliente(CadastroClientes cadastroClientes) {
        this.cadastroClientes = cadastroClientes;
        this.setLayout(null);
        botaoCadastrarCliente.setBounds(100, 100, 200, 50);
        botaoVisualizarClientes.setBounds(100, 200, 200, 50);
        this.add(botaoCadastrarCliente);
        this.add(botaoVisualizarClientes);

        botaoCadastrarCliente.addActionListener(e -> {
            CadastrarCliente cadastrarCliente = new CadastrarCliente(this.cadastroClientes);
            cadastrarCliente.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(cadastrarCliente);
            this.revalidate();
            this.repaint();
        });

        botaoVisualizarClientes.addActionListener(e -> {
            VisualizarCliente visualizarCliente = new VisualizarCliente(this.cadastroClientes);
            visualizarCliente.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(visualizarCliente);
            this.revalidate();
            this.repaint();
        });

    }
}
