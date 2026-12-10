package modelo;

public class Iluminacao extends Equipamento {
    private String tipoIluminacao;
    private int potencia;

    public Iluminacao(int codigo, String descricao, double valorDiaria, String tipoIluminacao, int potencia){
        super(codigo, descricao, valorDiaria);
        if (tipoIluminacao == null || tipoIluminacao.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o tipo de iluminação.");
        }
        if (potencia <= 0) {
            throw new IllegalArgumentException("A potência deve ser maior que zero.");
        }
        String tipo = tipoIluminacao.trim();
        if ("LED".equalsIgnoreCase(tipo)) {
            this.tipoIluminacao = "LED";
        } else if ("Refletor".equalsIgnoreCase(tipo)) {
            this.tipoIluminacao = "Refletor";
        } else if ("Laser".equalsIgnoreCase(tipo)) {
            this.tipoIluminacao = "Laser";
        } else {
            throw new IllegalArgumentException("Tipo de iluminação inválido.");
        }
        this.potencia = potencia;
    }

    public String getTipoIluminacao(){
        return this.tipoIluminacao;
    }

    public int getPotencia(){
        return this.potencia;
    }

    @Override
    public String getClassificacao() {
        return "Iluminação";
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Tipo: " + tipoIluminacao + "; potência: " + potencia + " W";
    }
    
    @Override 
    public double valorAluguel(int dias){
        return (this.getValorDiaria() * dias) + (this.getValorDiaria() *dias * 0.1);
    }
}
