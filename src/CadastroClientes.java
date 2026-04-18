import java.util.ArrayList;
import java.util.Scanner;

public class CadastroClientes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Sair");
            System.out.println("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); //Limpar buffer

            if (opcao == 1) {
                System.out.println("Nome: ");
                String nome = sc.nextLine();

                System.out.println("Idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                System.out.println("Email: ");
                String email = sc.nextLine();

                Cliente cliente = new Cliente(nome, idade, email);
                clientes.add(cliente);

                System.out.println("Cliente cadastrado com sucesso!");
            }
            else if (opcao == 2) {
                System.out.println("\nLista de clientes:");

                for (int i = 0; i < clientes.size(); i++) {
                    Cliente c = clientes.get(i);

                    System.out.println((i + 1) + " - " + c.nome +
                            " | Idade: " + c.idade +
                            " | Email: " + c.email);
                }
            }

        } while (opcao != 3);
        sc.close();
    }
}