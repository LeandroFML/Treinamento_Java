//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Esse é o Screen Match!");
        System.out.println("Filme: Top Gun: Maverick");

        int ano= 2022;
        System.out.println("Ano de lançamento: " + ano);
        boolean incluidoNoPlano= true;
        double notaDoFilme = 8.1;
        // Média calculada pelas médias de Leandro, Célia e Leandrinho.
        double media = (9.8 + 6.3 +  8.0 ) / 3;
        System.out.println(media);
        String sinopse = """
                Filme de aventura com galã dos anos 80
                Muito bom!
                Ano de lançamento
                """+ ano;

        System.out.println(sinopse);

        int classificacao = (int) (media/2);
        System.out.println(classificacao);
         double c = 20;
         int s =(int) (c*1.8) + 32;
        System.out.println(s);





    }
}