import java.util.Random; //biblioteca geradora de números
import java.util.Scanner; //biblioteca do scanner

public class PraticandoDeNovo3 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //configurando o scanner
        int numGerado = new Random().nextInt(100); //número que o java gerará
        int numAdivinhado = 0;
        int numTentativas = 0;

        while (numTentativas < 5) {
            System.out.println("Tente adivinhar... 5 tentativas!: ");
            numAdivinhado = scanner.nextInt();
            numTentativas++;

            if (numAdivinhado == numGerado) {
                System.out.println("Parabéns!!! você acertou em " +numTentativas+ " tentativa(s)");
                break;
            } else if (numAdivinhado < numGerado) {
                System.out.println("O número que estou pensando é maior que " + numAdivinhado);
            } else {
                System.out.println("O número que estou pensando é menor que " + numAdivinhado);
            }
        }
        if (numTentativas == 5 && numAdivinhado != numGerado) {
            System.out.println("Você não conseguiu adivinhar! o número que estava pensando era " + numGerado);
        }
    }
}
