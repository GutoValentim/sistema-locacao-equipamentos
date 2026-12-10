package modelo;

public abstract class Equipamento {
    private int codigo;
    private String descricao;
    private double valorDiaria;
    private boolean disponivel;

    public Equipamento(int codigo, String descricao, double valorDiaria){
        if (codigo <= 0) {
            throw new IllegalArgumentException("O código deve ser maior que zero.");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição não pode ficar vazia.");
        }
        if (!Double.isFinite(valorDiaria) || valorDiaria <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }
        this.codigo = codigo;
        this.descricao = descricao.trim();
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public String getDescricao(){
        return this.descricao;
    }

    public double getValorDiaria(){
        return this.valorDiaria;
    }

    public boolean estaDisponivel(){
        return this.disponivel;
    }

    public abstract String getClassificacao();

    public abstract String getDetalhesEspecificos();

    public void alugar(){
        if (this.estaDisponivel()){
            this.disponivel = false;
        }
        else {
            throw new IllegalStateException("O equipamento já está alugado");
        }
    }

    public void devolver(){
        if (! this.estaDisponivel()){
            this.disponivel = true;
        }
        else {
            throw new IllegalStateException("O equipamento já está disponível");
        }
    }

    public abstract double valorAluguel(int dias);
}
