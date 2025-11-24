public class Construcao {
    String nomeObra;
    String endereco;
    String dataInicio;

    Construcao(String nomeObra, String endereco, String dataInicio) {
        if (nomeObra == null || nomeObra.isBlank()) {
            this.nomeObra = "cargo invalido";
        } else {
            this.nomeObra = nomeObra;
        }

        this.endereco = endereco;
        this.dataInicio = dataInicio;
    }

    public String toString() {
        return nomeObra + " " + endereco + " " + dataInicio + "\n";
    }
}
