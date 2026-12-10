package modelo;

public class Cliente {
    private int identificacao;
    private String nome;
    private String telefone;
    private String email;

    public Cliente(int identificacao, String nome, String telefone, String email){
        if (identificacao <= 0) {
            throw new IllegalArgumentException("A identificação deve ser maior que zero.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone não pode ficar vazio.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O email não pode ficar vazio.");
        }
        this.identificacao = identificacao;
        this.nome = nome.trim();
        this.telefone = telefone.trim();
        this.email = email.trim();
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

}
