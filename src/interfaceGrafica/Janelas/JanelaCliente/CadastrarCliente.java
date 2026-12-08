package interfaceGrafica.Janelas.JanelaCliente;

import modelo.Cliente;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class CadastrarCliente extends JPanel {
    private JTextField campoNome = new JTextField();
    private JTextField campoTelefone = new JTextField();
    private JTextField campoEmail = new JTextField();
    private JLabel rotuloNome = new JLabel("Nome:");
    private JLabel rotuloTelefone = new JLabel("Telefone:");
    private JLabel rotuloEmail = new JLabel("Email:");
    private JButton botaoCadastrar = new JButton("Cadastrar");

    public CadastrarCliente() {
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
            // Lógica para cadastrar cliente
            String nome = campoNome.getText();
            String telefone = campoTelefone.getText();
            String email = campoEmail.getText();
            int identificacao = (int) (Math.random() * 10000); // Gera um ID aleatório para o cliente
            Cliente cliente = new Cliente(identificacao, nome, telefone, email);
            // Aqui você pode adicionar o cliente a uma lista ou banco de dados
            System.out.println("Cliente cadastrado: " + cliente.getNome() + ", ID: " + cliente.getIdentificacao());
        });
    }
}
