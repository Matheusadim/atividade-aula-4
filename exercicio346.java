import java.util.Scanner;

public class exercicio346 {

    public static void main(String[] args) {
        String frase;
        int op;

        Scanner leitor = new Scanner(System.in);

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Imprime o comprimento da frase");
            System.out.println("2 - Imprime os dois primeiros e os dois ultimos caracteres da frase");
            System.out.println("3 - Imprime a frase espelhada");
            System.out.println("4 - Termina o algoritmo");
            System.out.print("\nOPCAO: ");

            op = leitor.nextInt();
            leitor.nextLine(); 

            if (op == 1) {
                System.out.print("\nDigite uma frase: ");
                frase = leitor.nextLine();
                System.out.println("\nnumero de caracteres da frase: " + frase.length());
            } else if (op == 2) {
                System.out.print("\nDigite uma frase: ");
                frase = leitor.nextLine();

                if (frase.length() >= 2) {
                    System.out.println("\nos dois primeiros caracteres: " + frase.substring(0, 2));
                    System.out.println("os dois ultimos caracteres: " + frase.substring(frase.length() - 2));
                } else {
                    System.out.println("\nA frase precisa ter pelo menos 2 caracteres.");
                }
            } else if (op == 3) {
                System.out.print("\nDigite uma frase: ");
                frase = leitor.nextLine();
                System.out.print("\nFrase espelhada: ");
                for (int x = frase.length() - 1; x >= 0; x--) {
                    System.out.print(frase.charAt(x));
                }
                System.out.println();
            } else if (op == 4) {
                System.out.println("\nFim do algoritmo");
            } else {
                System.out.println("\nopcao nao disponivel");
            }

            System.out.println("\n\n");

        } while (op != 4);

        leitor.close();
    }
}