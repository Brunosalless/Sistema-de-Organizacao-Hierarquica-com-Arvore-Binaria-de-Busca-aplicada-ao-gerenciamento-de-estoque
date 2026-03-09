// Esta classe é a inteligência do sistema, as "prateleiras" organizadas do armazém.
public class ArvoresEstoque {
    // A árvore precisa de um ponto de partida. A 'raiz' é o primeiro produto do estoque.
    No raiz;

    public ArvoresEstoque() {
        this.raiz = null;
    }

    // --- LÓGICA DE INSERÇÃO ---
    // Metodo "fachada". Serve para que o arquivo Main consiga inserir algo
    // facilmente, acionando a engrenagem interna (inserirRecursivo).
    public void inserir(Produto produto) {
        raiz = inserirRecursivo(raiz, produto);
    }

    // O "motor" da árvore. Ele se chama recursivo porque chama a si mesmo
    // repetidas vezes até encontrar o lugar certo para o produto.
    private No inserirRecursivo(No atual, Produto produto) {
        // Caso Base: Desceu pela árvore e encontrou um espaço vazio? Cria a "caixa" aqui.
        if (atual == null) {
            return new No(produto);
        }

        // Regra da Árvore: Se o ID novo for MENOR, vai para a prateleira da ESQUERDA.
        if (produto.id < atual.produto.id) {
            atual.esquerda = inserirRecursivo(atual.esquerda, produto);
        }
        // Se o ID novo for MAIOR, vai para a prateleira da DIREITA.
        else if (produto.id > atual.produto.id) {
            atual.direita = inserirRecursivo(atual.direita, produto);
        }
        // Se não é menor nem maior, é IGUAL. Não duplicamos o nó, apenas somamos o estoque.
        else {
            atual.produto.quantidade += produto.quantidade;
            atual.produto.preco = produto.preco; // Atualiza para o preço mais recente
        }

        // Retorna o nó atual para reconectar as setas da árvore na volta da recursão.
        return atual;
    }

    // --- LÓGICA DE BUSCA ---
    public Produto buscar(int id) {
        No resultado = buscarRecursivo(raiz, id);
        if (resultado != null) {
            return resultado.produto;
        }
        return null;
    }

    // Funciona igual à inserção. Olha o ID: se for menor, procura na esquerda;
    // se for maior, procura na direita. Isso elimina metade do estoque a cada passo.
    private No buscarRecursivo(No atual, int id) {
        if (atual == null || atual.produto.id == id) {
            return atual;
        }
        if (id < atual.produto.id) {
            return buscarRecursivo(atual.esquerda, id);
        }
        return buscarRecursivo(atual.direita, id);
    }

    // --- LÓGICA DE PERCURSO (EM-ORDEM) ---
    public void exibirEstoqueEmOrdem() {
        if (raiz == null) {
            System.out.println("O estoque está vazio.");
        } else {
            System.out.println("\n--- ESTOQUE COMPLETO (Ordenado por ID) ---");
            exibirRecursivo(raiz);
            System.out.println("------------------------------------------");
        }
    }

    // A ordem das linhas aqui é crucial para imprimir em ordem crescente:
    private void exibirRecursivo(No atual) {
        if (atual != null) {
            exibirRecursivo(atual.esquerda); // 1. Visita todos os menores primeiro
            System.out.println(atual.produto.toString()); // 2. Imprime o nó atual
            exibirRecursivo(atual.direita); // 3. Visita todos os maiores depois
        }
    }
}