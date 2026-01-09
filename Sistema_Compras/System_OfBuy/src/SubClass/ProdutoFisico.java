package SubClass;

import Class.Produto;

public class ProdutoFisico extends Produto {

    private double peso;

    public ProdutoFisico(String nome, double preco, int quantidade, double peso) {
        super(nome, preco, quantidade);
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }
}
