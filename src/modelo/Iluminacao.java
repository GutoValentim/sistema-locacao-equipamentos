package modelo;

public class Iluminacao extends Equipamento {
    private String tipoIluminacao;
    private int potencia;

    public Iluminacao(int codigo, String descricao, double valorDiaria, String tipoIluminacao, int potencia){
        super(codigo, descricao, valorDiaria);
        this.tipoIluminacao = tipoIluminacao;
        this.potencia = potencia;
    }

    public String getTipoIluminacao(){
        return this.tipoIluminacao;
    }

    public int getPotencia(){
        return this.potencia;
    }
    
    @Override 
    public double valorAluguel(int dias){
        return (this.getValorDiaria() * dias) + (this.getValorDiaria() *dias * 0.1);
    }
}
