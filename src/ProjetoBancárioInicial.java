import java.util.Scanner;

public class ProjetoBancárioInicial {
    public static void main(String[] args) {
        int escolha = 0;
        double saldo = 4000;
        int i= 1;

        Scanner leitura = new Scanner(System.in);


        System.out.println("""
                *********************
                Dados iniciais do cliente:
                
                Nome: Leandro Francisco
                Tipo de conta: Corrente
                Saldo Incial: R$ 4000,00
                """);

        while (i == 1){
            System.out.println("""
                    Operações:
                    
                    1- Consultar saldos
                    2- Receber valor
                    3- Transferir valor
                    4- Sair 
                    
                    Digite a opção desejada:
                    """);
            escolha = leitura.nextInt();
            if(escolha == 1){
                System.out.println("Saldo atualizado: "+ saldo);
            }else if(escolha==2){
                System.out.println("Digite o valor a recebr: ");
                double receber = leitura.nextDouble();
                saldo = saldo + receber;
                System.out.println("Saldo atualizado: "+ saldo);
            }else if(escolha==3){
                System.out.println("Informe o valor que deseja transferir: ");
                double transferir = leitura.nextDouble();
                if(transferir > saldo){
                    System.out.println("Saldo indisponível para transferência");
                }else{
                saldo = saldo - transferir;
                System.out.println("Saldo atualizado: "+ saldo);}
            }else if(escolha==4){
                i = 2;
                System.out.println("Saindo...");
            }else{
                System.out.println("Opção indisponível.");
            }

        }
    }
}
