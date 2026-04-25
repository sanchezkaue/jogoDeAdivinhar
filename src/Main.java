import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random radom = new Random();
        int numeroSecreto = radom.nextInt(101); //limitado ate 100, o 101 é exclusivo

        Scanner scanner = new Scanner(System.in);
        int tentativas = 0;
        boolean acertou = false;

        System.out.println("JOGO DE ADIVINHAÇÂO");
        System.out.println("Digite um numero de 0 a 100");

        while (tentativas < 5 && !acertou) {
            System.out.println("tentativa " + (tentativas + 1) + ": ");
            int chute = scanner.nextInt();
            tentativas++;
            if (chute == numeroSecreto) {
                acertou = true;
                System.out.println("parabens voce acertou em " + tentativas + " tentativa(s)");
            } else if (chute < numeroSecreto) {
                System.out.println("o numero secreto é maior que o " + chute);
            } else {
                System.out.println("o numero secreto é menor que o " + chute);
            }

        }
        if (!acertou) {
            System.out.println("fim de jogo o numero era: " + numeroSecreto);
        }
        scanner.close();
    }
}
