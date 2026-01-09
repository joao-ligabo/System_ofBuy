package Principal;

import java.util.Scanner;
import Class.*;
import SubClass.ProdutoDigital;
import SubClass.ProdutoFisico;

public class RodarPrograma {
    Scanner input = new Scanner(System.in);
    Carrinho carrinho = new Carrinho();

    public void programa(){

        boolean continuar = true;
        while(continuar){

            System.out.println("Qual Produto quer cadastrar ?");
            System.out.println("1 - Digital , 2 - Fisico , 3 - Sair");
            System.out.print("Escolha uma opção: ");
            String opcao = input.nextLine();
            System.out.println(" ");

            if(opcao.equals("1")){

                System.out.print("Digite o nome do produto: ");
                String nome = input.nextLine();

                System.out.print("Digite o valor do produto: ");
                double valor = input.nextDouble();

                System.out.print("Digite a quantidade do produto: ");
                int quantidade = input.nextInt();

                System.out.print("Digite a quantidade de Mb do produto: ");
                int quantidadeMb = input.nextInt();

                input.nextLine();
                System.out.println(" ");

                ProdutoDigital produtoDigital = new ProdutoDigital(nome, valor, quantidade, quantidadeMb);
                carrinho.adicionarProduto(produtoDigital);
            }
            else if(opcao.equals("2")){

                System.out.print("Digite o nome do produto: ");
                String nome = input.nextLine();

                System.out.print("Digite o valor do produto: ");
                double valor = input.nextDouble();

                System.out.print("Digite a quantidade do produto: ");
                int quantidade = input.nextInt();

                System.out.print("Digite o peso do produto: ");
                double peso = input.nextDouble();

                ProdutoFisico produtoFisico = new ProdutoFisico(nome, valor, quantidade, peso);
                carrinho.adicionarProduto(produtoFisico);

                input.nextLine();
                System.out.println(" ");
            }
            else if(opcao.equals("3")){
                carrinho.ordenarPorNome();
                carrinho.listarProdutos();
                System.out.println(" ");

                System.out.println("Saindo do sistema...");
                continuar = false;
            }


        }
    }

}
