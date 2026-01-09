package SubClass;

import Class.Produto;

public class ProdutoDigital extends Produto {

    private double Mb;

    public ProdutoDigital(String nome, double preco, int quantidade, double Mb) {
        super(nome  , preco, quantidade);
        this.Mb = Mb;
    }

    public double getmB(){
        return Mb;
    }
}
