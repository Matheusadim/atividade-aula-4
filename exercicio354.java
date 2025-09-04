import java.util.Scanner;

public class exercicio354 {
    public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);

        int[] num = new int[15];

        for (int L = 0; L < 15; L++) {
            System.out.print("\nDigite o " + (L + 1) + "º numero: ");
            num[L] = leitor.nextInt();
        }

        System.out.println("\n\nRELACAO DOS NUMEROS\n");
        for (int L = 0; L < 15; L++) {
            System.out.print("\n" + (L + 1) + " - " + num[L]);
            if (num[L] % 2 == 0) {
                System.out.print(" e' PAR");
            } else {
                System.out.print(" e' IMPAR");
            }
        }
        
        System.out.println("\n");
        leitor.close();
}

}