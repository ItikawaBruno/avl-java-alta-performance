import avl.AVL;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* Fator Balanceamento: FB = hDir - hEsq;
        FB -> será avaliado em cada nó. */


        Scanner e  = new Scanner(System.in);
        AVL avl = new AVL();
        int opcao;
        do{
            System.out.println("0 - Sair");
            System.out.println("1 - Inserir");
            System.out.println("2 - Mostarar FB de cada nó");
            opcao = e.nextInt();

            switch (opcao){
                case 0:
                    System.out.println("Saindo...");
                    break;
                case 1:
                    System.out.print("Informe o dado a ser inserido na AVl: ");
                    int dado = e.nextInt();
                    avl.root = avl.inserirH(avl.root, dado);
                    break;
                case 2:
                    System.out.println("Apresentação da AVL");
                    avl.mostraFB(avl.root);
                    break;
                default:
                    System.out.println("Opção invalida");
            }

        }while(opcao != 0);

    }
}