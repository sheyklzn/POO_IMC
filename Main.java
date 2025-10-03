public class Main {
    public static void main(String[] args) {
        Pessoa pessoaComum = new Pessoa("João", 70, 1.75);
        Atleta atleta = new Atleta("Maria", 65, 1.70, "Natação");

        System.out.println(pessoaComum.getNome() + " - IMC: " + pessoaComum.calcularIMC());
        System.out.println(atleta.getNome() + " (Atleta - " + atleta.getEsporte() + ") - IMC ajustado: " + atleta.calcularIMC());
    }
}