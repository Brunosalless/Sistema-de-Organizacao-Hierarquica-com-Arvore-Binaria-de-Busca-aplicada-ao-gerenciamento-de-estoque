// Representa um ponto na estrutura (a "caixa" onde guardamos o hardware).
public class No {
    // O nó precisa guardar algo dentro dele. Aqui, ele guarda um objeto Produto.
    Produto produto;

    // Aqui está a mágica da Árvore Binária: cada nó tem duas "setas" (ponteiros)
    // que apontam para os próximos nós à esquerda ou à direita.
    No esquerda;
    No direita;

    // Construtor do Nó. Quando criamos um nó novo, ele recebe o produto,
    // mas suas setas começam como 'null' (vazias) porque ele ainda não tem "filhos".
    public No(Produto produto) {
        this.produto = produto;
        this.esquerda = null;
        this.direita = null;
    }
}