import java.util.Random;
import java.util.Scanner;

public class exercicios {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int n = 0;
        int f = 1;
        System.out.println("Digite um número para seu fatorial: ");
        n = leitura.nextInt();

        for (int i = 1; i <= n ; i++) {
        f = f*i;

        }

        System.out.println("O número "+n+" fatorado é "+f+".");
        }
}
