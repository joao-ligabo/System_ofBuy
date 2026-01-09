package Class;

import SubClass.ProdutoDigital;
import SubClass.ProdutoFisico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Carrinho {

    private List<Produto> produtos;

    public Carrinho() {
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        produtos.remove(produto);
    }

    public void listarProdutos() {
        for (Produto produto : produtos) {
            if (produto instanceof ProdutoDigital) {
                System.out.println("Produtos Digitais: ");
                System.out.println(produto);
                System.out.println(" ");
            } else if (produto instanceof ProdutoFisico) {
                System.out.println("Produtos Fisicos: ");
                System.out.println(produto);
            }
        }
    }

    public void ordenarPorNome() {
        Collections.sort(produtos, Comparator.comparing(Produto::getNome));
    }

}
