import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Tente descobrir o numero secreto!");
        int numeroSecreto = new Random().nextInt(10);
        int tentativas = 0;
        int chute = 0;

        while (tentativas < 5) {
            System.out.println("Digite um numero entre 0 e 10: ");
            chute = leitura.nextInt();
            tentativas++;

            if (chute == numeroSecreto) {
                System.out.println("Parabéns, você acertou em " + tentativas + " tentativas!");
                break;
            } else if (chute < numeroSecreto) {
                System.out.println("O numero e maior!");
            } else {
                System.out.println("O numero e menor!");
            }

        }
        if (tentativas == 5 && chute != numeroSecreto) {
            System.out.println("Você não acertou o numero em 5 tentativas! O numero era: " + numeroSecreto);
    }
    }
}
