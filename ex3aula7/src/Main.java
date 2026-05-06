//ex3aula8 Italo Trindade
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] vetor = new int[10];
        Random random = new Random();


        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(10) + 1;
        }


        System.out.print("Vetor sorteado: ");
        for (int num : vetor) {
            System.out.print(num + " ");
        }
        System.out.println();


        int menor = vetor[0];
        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }

        System.out.println("Menor elemento: " + menor);
    }
}
