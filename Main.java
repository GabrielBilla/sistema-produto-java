
import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int qtdPro;

        System.out.println("Quantos produtos? ");
        qtdPro = sc.nextInt();
        sc.nextLine();

        String[] nomeProduto = new String[100];
        double[] precoProduto = new double[100];

        for(int i = 0; i < qtdPro; i++){
            System.out.println("Nome do produto " + (i + 1)  + ":");
            nomeProduto[i] = sc.nextLine();
            System.out.println("Preço: ");
            precoProduto[i] = sc.nextInt();
            sc.nextLine();
        }


        System.out.println("--- PRODUTOS CADASTRADOS ---");
        System.out.println("QUANTIDADE DE PRODUTOS NO SISTEMA: " + qtdPro);


        double maiorPreco = precoProduto[0];
        double menorPreco = precoProduto[0];
        String maiorNome = nomeProduto[0];
        String menorNome = nomeProduto[0];

        for(int i = 0 ; i < qtdPro; i++){
            if(precoProduto[i] > maiorPreco){
                maiorPreco = precoProduto[i];
                maiorNome = nomeProduto[i];
            }

            if (precoProduto[i] < menorPreco){
                menorPreco = precoProduto[i];
                menorNome = nomeProduto[i];
            }
        }


        double soma = 0;
        for(int i = 0; i < qtdPro; i++){
            soma += precoProduto[i];
        }

        double media  = soma / qtdPro;

        String nomePesquisa;
        int opcaoItem = 0;
        System.out.println("Produto mais barato: "+ menorNome + " -  R$ " + menorPreco);
        System.out.println("Produto mais caro: "+ maiorNome + " -  R$ " + maiorPreco);
        System.out.println("TOTAL DO ESTOQUE: R$" + soma);
        System.out.printf("MEDIA DE PREÇO DOS PRODUTOS: R$ %.2f%n", media);


        while(opcaoItem != 5){
            System.out.println("--------------------------------");
            System.out.println("--- OPÇÕES ---");
            System.out.println("LISTA DE PRODUTOS DIGITE [1]: ");
            System.out.println("DESEJA PESQUISAR UM PRODUTO ESPECIFICO? [2] ");
            System.out.println("DESEJA CADASTRAR MAIS UM PRODUTO: [3]");
            System.out.println("DESEJA REMOVER UM PRODUTO DA LISTA: [4]");
            System.out.println("ENCERRAR PROGRAMA [5]");
            opcaoItem = sc.nextInt();

            sc.nextLine();
            if(opcaoItem == 1){
                for(int i = 0; i<qtdPro; i++){
                    System.out.println(nomeProduto[i] + " - R$ "+ precoProduto[i]);
                }
            }

            else if(opcaoItem == 2){
                System.out.println("NOME DO PRODUTO: ");
                nomePesquisa = sc.nextLine();

                boolean achou = false;
                for(int i = 0; i <qtdPro; i++){
                    if(nomePesquisa.equalsIgnoreCase(nomeProduto[i])){
                        System.out.println("PRODUTO: " + nomeProduto[i] + " - R$ " + precoProduto[i]);
                        achou = true;
                    };
                }
                if(!achou){
                    System.out.println("PRODUTO NAO ENCONTRADO.");
                }

            }
            else if (opcaoItem == 3){
                System.out.println("Nome do produto: ");
                nomeProduto[qtdPro] = sc.nextLine();
                System.out.println("Preço: ");
                precoProduto[qtdPro] = sc.nextInt();
                sc.nextLine();
                System.out.println("PRODUTO CADASTRADO COM SUCESSO. ");
                qtdPro++;
            }else if(opcaoItem == 4){
                String nomeRemover;
                System.out.println("DIGITE O NOME DO PRODUTO: ");
                nomeRemover = sc.nextLine();
                for(int i = 0; i < qtdPro; i++){
                    if(nomeRemover.equalsIgnoreCase(nomeProduto[i])){
                        for(int j = i; j < qtdPro - 1; j++){
                            nomeProduto[j] = nomeProduto[j + 1];
                            precoProduto[j] = precoProduto[j + 1];
                        }
                        qtdPro--;
                        System.out.println("PRODUTO REMOVIDO COM SUCESSO! ");
                    }
                }


            }
            else if(opcaoItem == 5) {
                System.out.println("Programa encerrado.");
            }
            else{
                System.out.println("Opção invalida.");
            }

        }




        sc.close();



    }




}