import java.util.Random;
import java.util.Scanner;

public class PraticandoDeNovo2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numGerado = new Random().nextInt(100);
        int numAdivinhado = 0;
        int numTentaivas = 0;

        while (numTentaivas < 5) {
            System.out.println("adivinhe! 5 tenativas: ");
            numAdivinhado = scanner.nextInt();
            numTentaivas++;

            if (numAdivinhado == numGerado) {
                System.out.println("Você acertou em " + numTentaivas + " tentativa(s)!");
                break;
            } else if (numAdivinhado != numGerado && numAdivinhado > numGerado) {
                System.out.println("o número que estou pensando é menor que " + numAdivinhado);
            } else {
                System.out.println("o número que estou pensando é maior que " + numAdivinhado);
            }
        if (numTentaivas == 5 && numAdivinhado != numGerado) {
            System.out.println("você não acertou o número! o número que estava pensando era " + numGerado);
        }

        }
    }
}
