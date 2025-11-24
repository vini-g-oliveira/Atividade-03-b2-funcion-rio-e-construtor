public class Vinculo {
    String  vincularfuncionario;
    String vincularconstrucao;

    public Vinculo(String Vconstrucao, String Vfuncionario) {
        this.vincularfuncionario = Vfuncionario;
        this.vincularconstrucao = Vconstrucao;
    }


    public String toString() {
        return "Vinculo"+ vincularconstrucao + " "+ vincularfuncionario;
    }
}