import java.util.Random;
import java.util.Scanner;

// Classe principale du jeu de devinettes
public class Main {

    public static void main(String[] args) {

        // On crée un objet pour générer des nombres aléatoires
        Random random = new Random();

        // On génère un nombre aléatoire entre 1 et 100
        int nombreSecret = random.nextInt(100) + 1;

        // On crée un objet pour lire ce que l'utilisateur tape
        Scanner scanner = new Scanner(System.in);

        // Le nombre maximum d'essais autorisés
        int maxEssais = 10;

        // Le nombre d'essais utilisés
        int essais = 0;

        // Variable pour savoir si le joueur a gagné
        boolean gagne = false;

        System.out.println("=== Bienvenue dans le Jeu de Devinettes ! ===");
        System.out.println("Devine un nombre entre 1 et 100");
        System.out.println("Tu as 10 essais !");
        System.out.println("==========================================");

        // La boucle continue tant que le joueur n'a pas gagné et a encore des essais
        while (essais < maxEssais && gagne == false) {

            System.out.print("Essai " + (essais + 1) + "/10 - Entre un nombre : ");

            // On lit le nombre entré par l'utilisateur
            int nombreJoueur = scanner.nextInt();

            // On augmente le compteur d'essais
            essais = essais + 1;

            // On compare le nombre du joueur avec le nombre secret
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

        // Si le joueur n'a pas gagné après 10 essais
        if (gagne == false) {
            System.out.println("😢 Tu as perdu ! Le nombre secret était : " + nombreSecret);
        }

        // On ferme le scanner
        scanner.close();
    }
}