// Esta classe é o nosso "molde" para os produtos (o hardware físico do estoque).
public class Produto {
    // O 'id' é a peça mais importante: ele é a "chave" usada pela árvore
    // para decidir se o produto vai para a prateleira da esquerda ou da direita.
    int id;
    String nome;
    int quantidade;
    double preco;

    // Este é o Construtor. Quando digitamos "new Produto(...)",
    // ele pega os valores digitados e os salva dentro do objeto recém-criado.
    public Produto(int id, String nome, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    // Sobrescreve (Override) o comportamento padrão do Java para imprimir os dados
    // como um texto formatado, incluindo o preço com duas casas decimais.
    @Override
    public String toString() {
        return "[ID: " + id + "] " + nome + " - Estoque: " + quantidade + " un. | Valor: R$ " + String.format("%.2f", preco);
    }
}