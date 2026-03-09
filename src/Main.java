import java.util.Scanner;

// A ponte entre o usuário e o sistema de estoque.
public class Main {
    public static void main(String[] args) {
        // Ativa o leitor de teclado do Java.
        Scanner scanner = new Scanner(System.in);

        // Cria a árvore vazia na memória, pronta para ser usada.
        ArvoresEstoque estoque = new ArvoresEstoque();
        int opcao = 0;

        // Pré-cadastrando itens para não precisar digitar do zero toda vez ao testar.
        estoque.inserir(new Produto(50, "Placa Mãe B550", 10, 850.50));
        estoque.inserir(new Produto(20, "Memória RAM 16GB", 30, 250.00));
        estoque.inserir(new Produto(70, "Processador Ryzen 5", 15, 1200.00));

        // Cria um loop infinito. O menu continuará aparecendo até o usuário digitar 4.
        while (opcao != 4) {
            System.out.println("\n--- SISTEMA DE ESTOQUE (ÁRVORE BINÁRIA) ---");
            System.out.println("1. Inserir/Atualizar produto");
            System.out.println("2. Buscar produto por ID");
            System.out.println("3. Listar estoque completo");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            // Verificação de segurança: evita que o programa quebre se digitarem uma letra.
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Macete do Java: limpa o 'Enter' preso no teclado.
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }

            // Funciona como vários blocos if/else para direcionar a ação do usuário.
            switch (opcao) {
                case 1:
                    System.out.print("Digite o ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Digite o Nome do produto: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite a Quantidade: ");
                    int qtd = scanner.nextInt();

                    System.out.print("Digite o Valor (Ex: 150,00): ");
                    double preco = scanner.nextDouble();
                    scanner.nextLine();

                    estoque.inserir(new Produto(id, nome, qtd, preco));
                    System.out.println("Produto registrado com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o ID para busca: ");
                    int idBusca = scanner.nextInt();
                    scanner.nextLine();

                    Produto p = estoque.buscar(idBusca);

                    if (p != null) {
                        System.out.println("Produto Encontrado: " + p.toString());
                    } else {
                        System.out.println("Produto não encontrado no estoque.");
                    }
                    break;

                case 3:
                    estoque.exibirEstoqueEmOrdem();
                    break;

                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}