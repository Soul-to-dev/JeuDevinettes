import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        int nombreSecret = random.nextInt(100) + 1;

        Scanner scanner = new Scanner(System.in);

        int maxEssais = 10;

        int essais = 0;

        boolean gagne = false;

        System.out.println("=== Bienvenue dans le Jeu de Devinettes ! ===");
        System.out.println("Devine un nombre entre 1 et 100");
        System.out.println("Tu as 10 essais !");
        System.out.println("==========================================");

        // La boucle continue tant que le joueur n'a pas gagné et a encore des essais
        while (essais < maxEssais && gagne == false) {

            System.out.print("Essai " + (essais + 1) + "/10 - Entre un nombre : ");

            int nombreJoueur = scanner.nextInt();

            essais = essais + 1;

            if (nombreJoueur < nombreSecret) {
                System.out.println("Trop petit ! Essaie plus grand.");

            } else if (nombreJoueur > nombreSecret) {
                System.out.println("Trop grand ! Essaie plus petit.");

            } else {
                // Le joueur a trouvé le bon nombre !
                gagne = true;
                System.out.println("🎉 Bravo ! Tu as trouvé le nombre " + nombreSecret + " en " + essais + " essais !");
            }
        }

        if (gagne == false) {
            System.out.println("😢 Tu as perdu ! Le nombre secret était : " + nombreSecret);
        }

        scanner.close();
    }
}
