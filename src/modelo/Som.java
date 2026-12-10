package modelo;

public class Som extends Equipamento {
    private int potencia;
    private int qntCanais;

    public Som(int codigo, String descricao, double valorDiaria, int potencia, int qntCanais){
        super(codigo, descricao, valorDiaria);
        if (potencia <= 0 || qntCanais <= 0) {
            throw new IllegalArgumentException("Potência e quantidade de canais devem ser maiores que zero.");
        }
        this.potencia = potencia;
        this.qntCanais = qntCanais;
    }

    public int getPotencia(){
        return this.potencia;
    }

    public int getQntCanais(){
        return this.qntCanais;
    }

    @Override
    public String getClassificacao() {
        return "Som";
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Potência: " + potencia + " W; canais: " + qntCanais;
    }

    @Override 
    public double valorAluguel(int dias){
        return this.getValorDiaria() * dias;
    }
}
