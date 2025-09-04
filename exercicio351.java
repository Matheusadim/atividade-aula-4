import java.util.Scanner;

public class exercicio351 {
	public static void main(String[] args) {
		 Scanner leitor = new Scanner(System.in);

        int num;
        String[] nomes = new String[5];

        for (int L = 0; L < 5; L++) {
            System.out.print("\nNome " + (L + 1) + ": ");
            nomes[L] = leitor.nextLine();
        }

        System.out.print("\nDigite o numero da pessoa: ");
        num = leitor.nextInt();

        while (num < 1 || num > 5) {
            System.out.println("\nNumero fora do intervalo");
            System.out.print("Digite o numero da pessoa: ");
            num = leitor.nextInt();
        }

        System.out.println("\n" + nomes[num - 1]);

        leitor.close();
	}
}


