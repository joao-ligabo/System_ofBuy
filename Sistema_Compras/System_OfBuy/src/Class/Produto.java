package Class;

public class Produto{

    //Attribute
    private String nome;
    private double preco;
    private int quantidade;

    // Method Constructor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    //Method Get
    public String getNome() {
        return nome;
    }


    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        return "Produto: " + getNome() + " -  R$" + getPreco() + " -  Quantidade: " + getQuantidade();
    }
}
