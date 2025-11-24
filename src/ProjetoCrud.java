import java.util.ArrayList;
import java.util.Scanner;

public class ProjetoCrud {
    public static int vincularObra;
    public static int VincularFuncionario;

    public static ArrayList<Funcionario> Funcionarios = new ArrayList<Funcionario>();
    public static ArrayList<Construcao> Construcao = new ArrayList<Construcao>();
    public static ArrayList<Vinculo> vinculos = new ArrayList<Vinculo>();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao = 0;

        do {
            //OPCOES FUNCIONARIO
            System.out.println("|------------------MENU------------------|");
            System.out.println("|1 - Adicionar Funcionario               |");
            System.out.println("|2 - Consultar Funcionario               |");
            System.out.println("|3 - Atualizar Funcionario               |");
            System.out.println("|4 - Excluir Funcionario                 |");
            System.out.println("|5 - Adicionar Construcao                |");
            System.out.println("|6 - Remover Construcao                  |");
            System.out.println("|7 - Atualizar Construcao                |");
            System.out.println("|8 - Consultar Construcao                |");
            System.out.println("|9 - Vincular um funcionario a contrucao |");
            System.out.println("|10 - Remover um funcionario a contrucao |");
            System.out.println("|11 - Consultar vinculo                  |");
            System.out.println("|-1 - Sair                               |");
            System.out.println("|----------------------------------------|");
            opcao = scan.nextInt();

            if (opcao == 1) {
                Addfuncionario();
            }
            if (opcao == 2) {
                ConsultarFuncionario();
            }
            if (opcao == 3) {
                AtualizarFuncionario();
            }
            if (opcao == 4) {
                removerFuncionario();
            }

//Parte da construcao
            if (opcao == 5) {
                AdicionarConstrucao();
            }
            if (opcao == 6) {
                RemoverConstrucao();
            }
            if (opcao == 7) {
                AtualizarConstrucao();
            }
            if (opcao == 8) {
                ConsultaConstrucao();
            }
            if (opcao == 9) {
                Vincular();
            }
            if (opcao == 10) {

            }
            if (opcao == 11) {
                ConsultarVInculo();
            }


        } while (opcao != -1);
    }

    //vincular obra e funcionario
    public static void Vincular() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Qual funcionário deseja vincular? (digite o id)");
        ConsultarFuncionario();
        int idFuncionario = scan.nextInt();
        scan.nextLine();

        System.out.println("Qual construção deseja vincular? (digite o id)");
        ConsultaConstrucao();
        int idConstrucao = scan.nextInt();
        scan.nextLine();

        String nomeFuncionario = Funcionarios.get(idFuncionario).toString();
        String nomeConstrucao = Construcao.get(idConstrucao).toString();

        Vinculo vincular = new Vinculo(nomeFuncionario, nomeConstrucao);
        vinculos.add(vincular);
    }

    public static void ConsultarVInculo() {
        for (int i = 0; i < vinculos.size(); i++) {
            System.out.printf("id: %d - %s%n", i, vinculos.get(i).toString());
        }
    }


    //parte da construcao
    //ADICIONAR CONSTRUCAO
    public static void AdicionarConstrucao() {
        Scanner scan = new Scanner(System.in);
        int resposta = 0;

        do {

            System.out.println("Informe o nome da obra");
            String nomeObra = scan.nextLine();

            System.out.println("Informe o endereço da obra");
            String enderecoObra = scan.nextLine();

            System.out.println("Qual a data incial da obra");
            String dataInicial = scan.nextLine();

            Construcao Constru = new Construcao(nomeObra, enderecoObra, dataInicial);
            Construcao.add(Constru);
            System.out.println("Deseja adicionar mais?: 1=sim, 0=nao ");
            resposta = scan.nextInt();
            scan.nextLine();

        } while (resposta == 1);

    }

    //REMOVER CONTRUCAO
    public static void RemoverConstrucao() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Qual Construcao deseja remover?: ");
        int removerobra = scan.nextInt();
        Construcao.remove(removerobra);
    }

    //ATUALIZAR CONSTRUCAO
    public static void AtualizarConstrucao() {
        ConsultaConstrucao();
        Scanner scan = new Scanner(System.in);
        System.out.println("Informe o nome da obra: ");
        int removerconstrucao = scan.nextInt();
        Construcao.remove(removerconstrucao);
        scan.nextLine();
        System.out.println("Informe o endereço da obra: ");
        String nomeObra = scan.nextLine();

        System.out.println("Qual a data incial da obra: ");
        String enderecoObra = scan.nextLine();

        System.out.println("Qual a data incial da obra: ");
        String dataInicial = scan.nextLine();
        scan.nextLine();

        Construcao Constru = new Construcao(nomeObra, enderecoObra, dataInicial);
        Construcao.add(Constru);
    }


    //CONSULTAR CONSTRUCAO
    public static void ConsultaConstrucao() {
        for (Construcao construcao : Construcao) {
            System.out.printf("id: %d - %s", Construcao.indexOf(construcao), construcao.toString());
        }
    }


    //Parte dos funcionarios

    //ATUALIZAR FUNCIONARIO
    public static void AtualizarFuncionario() {
        ConsultarFuncionario();
        Scanner scan = new Scanner(System.in);
        System.out.println("Qual funcionario deseja atualizar:?: ");
        int removerfuncionario = scan.nextInt();
        Funcionarios.remove(removerfuncionario);
        scan.nextLine();
        System.out.println("Fale o nome do Funcionario: ");
        String nome = scan.nextLine();

        System.out.println("Qual o cargo: chefe, ajudante");
        String cargo = scan.nextLine();

        System.out.println("Qual o salario do Funcionario: ");
        double salario = scan.nextDouble();
        scan.nextLine();

        Funcionario func = new Funcionario(nome, cargo, salario);
        Funcionarios.add(func);


    }

    //REMOVER FUNCIONARIO
    public static void removerFuncionario() {
        Scanner scan = new Scanner(System.in);
        ConsultarFuncionario();
        System.out.println("Qual funcionario deseja remover?: ");
        int removerfuncionario = scan.nextInt();
        Funcionarios.remove(removerfuncionario);

    }

    //ADICIONAR FUNCIONARIO
    public static void Addfuncionario() {
        Scanner scan = new Scanner(System.in);
        int resposta = 0;
        do {
            System.out.println("Fale o nome do Funcionario: ");
            String nome = scan.nextLine();

            System.out.println("Qual o cargo: chefe, ajudante");
            String cargo = scan.nextLine();

            System.out.println("Qual o salario do Funcionario: ");
            double salario = scan.nextDouble();

            Funcionario func = new Funcionario(nome, cargo, salario);
            Funcionarios.add(func);

            System.out.println("Deseja adicionar mais?: 1=sim, 0=nao ");
            resposta = scan.nextInt();
            scan.nextLine();
        } while (resposta == 1);
    }


    //CONSULTAR FUNCIONARIO
    public static void ConsultarFuncionario() {
        for (Funcionario funcionario : Funcionarios) {
            System.out.printf("id: %d - %s", Funcionarios.indexOf(funcionario), funcionario.toString());
        }
    }
}

