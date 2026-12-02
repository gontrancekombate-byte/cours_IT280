
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 */

public class Caisse {
    public static void main(String[] args) {

        int montant = 3000;
        char mode = 'M';
        int ticket = 1;

        if (mode == 'M') {
            System.out.println("Client mobile");
        }

        if (montant > 5000) {
            System.out.println("Remise de 5 %");
        }

        switch (mode) {
            case 'E':
                System.out.println("Paiement en espèces");
                break;

            case 'M':
                System.out.println("Paiement mobile");
                break;

            case 'C':
                System.out.println("Paiement par carte");
                break;
        }

        while (ticket <= 3) {
            System.out.println("Impression du ticket " + ticket);
            ticket++;
        }
    }
}
