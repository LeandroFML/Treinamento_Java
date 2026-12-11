import java.util.Random;
import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int na = new Random().nextInt(100);
        int nd = 0;
        int tentativas=0;
        System.out.println(na);

        for (int i = 0; i < 5; i++) {
            System.out.println("Digite o número: ");
            nd = leitura.nextInt();
            tentativas ++;

            if(nd == na){
                System.out.println("Acertou");
                i = 10;
            } else if (nd < na) {
                System.out.println("Número digitado é menor");

            }else{
                System.out.println("Número digitado é maior");
            }


        }
        if (tentativas == 5 && na!=nd){
            System.out.println("Fim das tentativas, o número era: " + na);
        }
    }
}
