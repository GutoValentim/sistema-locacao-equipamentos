package interfaceGrafica.Janelas.JanelaCliente;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import modelo.Cliente;
import servico.CadastroClientes;

public class CadastrarCliente extends JPanel {
    private final CadastroClientes cadastroClientes;
    private JTextField campoNome = new JTextField();
    private JTextField campoTelefone = new JTextField();
    private JTextField campoEmail = new JTextField();
    private JLabel rotuloNome = new JLabel("Nome:");
    private JLabel rotuloTelefone = new JLabel("Telefone:");
    private JLabel rotuloEmail = new JLabel("Email:");
    private JButton botaoCadastrar = new JButton("Cadastrar");

    public CadastrarCliente(CadastroClientes cadastroClientes) {
        this.cadastroClientes = cadastroClientes;
        this.setLayout(null);
        rotuloNome.setBounds(100, 50, 100, 30);
        campoNome.setBounds(200, 50, 200, 30);
        rotuloTelefone.setBounds(100, 100, 100, 30);
        campoTelefone.setBounds(200, 100, 200, 30);
        rotuloEmail.setBounds(100, 150, 100, 30);
        campoEmail.setBounds(200, 150, 200, 30);
        botaoCadastrar.setBounds(200, 200, 200, 50);

        this.add(rotuloNome);
        this.add(campoNome);
        this.add(rotuloTelefone);
        this.add(campoTelefone);
        this.add(rotuloEmail);
        this.add(campoEmail);
        this.add(botaoCadastrar);

        botaoCadastrar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String telefone = campoTelefone.getText().trim();
            String email = campoEmail.getText().trim();
            try {
                Cliente cliente = cadastroClientes.cadastrarCliente(nome, telefone, email);
                JOptionPane.showMessageDialog(
                    this,
                    "Cliente cadastrado: " + cliente.getNome()
                        + ", ID: " + cliente.getIdentificacao()
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Não foi possível cadastrar o cliente",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
