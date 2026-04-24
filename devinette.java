import java.util.Scanner;
import java.util.Random;

public class devinette {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 10;

        System.out.println(" Bienvenue dans le jeu de devinettes !");
        System.out.println("Tu as 10 essais pour trouver le nombre entre 1 et 100.");

        for (int i = 1; i <= attempts; i++) {

            System.out.print("Essai " + i + " - Entre un nombre : ");
            int guess = scanner.nextInt();

            if (guess == secretNumber) {
                System.out.println(" Bravo ! Tu as gagné !");
                scanner.close();
                return;
            }
            else if (guess < secretNumber) {
                System.out.println(" C'est plus grand !");
            }
            else {
                System.out.println(" C'est plus petit !");
            }
        }

        System.out.println(" Perdu ! Le nombre était : " + secretNumber);
        scanner.close();
    }
}