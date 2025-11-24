public class Funcionario {
    String nome;
    String cargo;
    double salario;

    Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        validarcargo(cargo);
        this.salario = salario;
    }


    public void validarcargo(String cargo) {
        //verificar cargo
        if (cargo == null || cargo.isBlank()) {
            this.cargo = "cargo invalido";

        } else if ((cargo.equals("chefe") || cargo.equals("ajudante"))) {
            this.cargo = cargo;

        } else {
            this.cargo = "cargo invalido";
        }

    }

    public String toString() {
        return nome + " " + cargo + " " + salario + "\n";
    }


}