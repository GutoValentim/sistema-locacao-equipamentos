package modelo;

public class Cliente {
    private int identificacao;
    private String nome;
    private String telefone;
    private String email;

    public Cliente(int identificacao, String nome, String telefone, String email){
        this.identificacao = identificacao;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public int getIdentificacao(){
        return this.identificacao;
    }

    public String getNome(){
        return this.nome;
    }

    public String getTelefone(){
        return this.telefone;
    }

    public String getEmail(){
        return this.email;
    }

    public void cadastrarCliente(int identificacao, String nome, String telefone, String email) {
        Cliente cliente = new Cliente(identificacao, nome, telefone, email);
    }

}
