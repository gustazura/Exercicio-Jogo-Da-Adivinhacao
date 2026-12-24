import java.util.Random;
import java.util.Scanner;

public class PraticandoDeNovo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numTentativas = 0;
        int numAdivinhado = 0;
        int numGerado = new Random().nextInt(100);;

        while (numTentativas < 5) {
            System.out.println("Tente adivinhar o número que estou pensando! Você tem 5 tentantivas!: ");
            numAdivinhado = scanner.nextInt();
            numTentativas++;

            if (numAdivinhado > numGerado) {
                System.out.println("O número que estou pensando é menor que "+ numAdivinhado);
            } else {
                System.out.println("O número que estou pensando é maior que "+ numAdivinhado);
            }

            if (numAdivinhado == numGerado && numTentativas == 1) {
                System.out.println("QUE SORTE! VOCÊ ACERTOU O NÚMERO NA PRIMEIRA TENTATIVA!!!");
                break;
            } else if (numAdivinhado == numGerado && numTentativas == 5) {
                System.out.println("Você acertou na última tentativa!");
                break;
            } else if (numAdivinhado == numGerado) {
                System.out.println("Parabéns! Você acertou o número!");
                break;
            }
        }
        if (numTentativas == 5 && numAdivinhado != numGerado) {
            System.out.println("Você tentou 5 vezes e não acertou! o número que estava pensando era " + numGerado);
        }
    }
}
