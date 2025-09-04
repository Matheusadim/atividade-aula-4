import java.util.Scanner;
import java.util.Locale;

public class exercicio348 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner leitor = new Scanner(System.in);

        String[] nomes = new String[5];
        double[] pr1 = new double[5];
        double[] pr2 = new double[5];
        double[] media = new double[5];

        System.out.println("--- ENTRADA DE DADOS ---");
        for (int L = 0; L < 5; L++) {
            System.out.print("\nDigite o " + (L + 1) + "º nome: ");
            nomes[L] = leitor.nextLine();

            System.out.print("Digite a 1ª nota: ");
            pr1[L] = leitor .nextDouble();

            System.out.print("Digite a 2ª nota: ");
            pr2[L] = leitor.nextDouble();
            
            leitor.nextLine(); 

            media[L] = (pr1[L] + pr2[L]) / 2.0;
        }

        System.out.println("\n\n\n\t\t\t\tRELACAO FINAL\n");
        for (int L = 0; L < 5; L++) {
            System.out.println((L + 1) + " - " + nomes[L]);
            System.out.println(pr1[L] + "\t" + pr2[L] + "\t" + media[L]);
            System.out.println();
        }

        leitor.close();
    }
}