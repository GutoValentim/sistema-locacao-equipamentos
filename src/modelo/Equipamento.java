package modelo;

public abstract class Equipamento {
    private int codigo;
    private String descricao;
    private double valorDiaria;
    private boolean disponivel;

    public Equipamento(int codigo, String descricao, double valorDiaria){
        this.codigo = codigo;
        this.descricao = descricao;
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

    public void cadastrarEquipamento(int codigo, String descricao, double valorDiaria){
        Equipamento equipamento = new Equipamento (codigo, descricao, valorDiaria) {
            @Override
            public double valorAluguel(int dias) {
                return 0;
            }

        };
    }

    public abstract double valorAluguel(int dias);
}
