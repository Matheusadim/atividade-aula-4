import java.util.Scanner;
import java.util.Locale;

public class exercicio356 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner leitor = new Scanner(System.in);

        int L;
        String[] nomes = new String[15];
        String[] sit = new String[15];
        double[] pr1 = new double[15];
        double[] pr2 = new double[15];
        long[] media = new long[15];

        for (L = 0; L < 15; L++) {
            System.out.print("\n\nDigite o " + (L + 1) + "º nome: ");
            nomes[L] = leitor.nextLine();

            while (nomes[L].length() > 30) {
                System.out.println("\nNomes com ate 30 caracteres.");
                System.out.print("\n\nDigite o " + (L + 1) + "º nome: ");
                nomes[L] = leitor.nextLine();
            }
            
            nomes[L] = String.format("%-30s", nomes[L]);

            System.out.print("\nDigite a 1ª nota: ");
            pr1[L] = leitor.nextDouble();

            System.out.print("\nDigite a 2ª nota: ");
            pr2[L] = leitor.nextDouble();
            leitor.nextLine();

            double mediaCalculada = (pr1[L] + pr2[L]) / 2.0;
            media[L] = Math.round(mediaCalculada);

            if (media[L] >= 5) {
                sit[L] = "AP";
            } else {
                sit[L] = "RP";
            }
        }

        System.out.println("\n\n\n\t\t\t\tRELACAO FINAL\n");
        for (L = 0; L < 15; L++) {
            System.out.println(
                (L + 1) + "- " + nomes[L] + "\t" + pr1[L] + "\t" + pr2[L] + 
                "\t" + media[L] + "\t" + sit[L]
            );
        }
        
        System.out.println("\n");
        leitor.close();
    }
}