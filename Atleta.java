public class Atleta extends Pessoa {
    private String esporte;

    public Atleta(String nome, double peso, double altura, String esporte) {
        super(nome, peso, altura);
        this.esporte = esporte;
    }

    public String getEsporte() {
        return esporte;
    }

    public void setEsporte(String esporte) {
        this.esporte = esporte;
    }

    @Override
    public double calcularIMC() {
        double imcOriginal = super.calcularIMC();
        return imcOriginal * 0.95;
    }
}