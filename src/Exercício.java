import java.util.Random;
import java.util.Scanner;

public class Exercício {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numTentativas = 0;
        int numAdivinhar = 0;
        int numGerado = new Random().nextInt(100);;

        while (numTentativas < 5) {
            System.out.println("Tente adivinhar o número que estou pensando... 5 Tentativas!");
            numAdivinhar = scanner.nextInt();
            numTentativas++;
            if (numAdivinhar == numGerado) {
                System.out.println("Que sorte! Você adivinhou o número que eu estava pensando em " + numTentativas);
                break;
            }

            if (numAdivinhar < numGerado) {
                System.out.println("O número que estou pensando é maior que " + numAdivinhar);
            } else {
                System.out.println("O número que estou pensando é menor que " + numAdivinhar);
            }
        }
        if (numTentativas == 5 && numAdivinhar != numGerado)
            System.out.println("Você tentou 5 vezes e não adivinhou! o número que estava pensando era " + numGerado);
    }
}
