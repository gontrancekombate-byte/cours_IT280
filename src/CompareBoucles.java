
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 */

public class CompareBoucles {

    public static void main(String[] args) {

        int solde = 3000;
        int retrait = 7000;

        System.out.println("Test avec while");

        while (solde >= retrait) {

            System.out.println("Retrait effectue");
            solde = solde - retrait;
        }

        System.out.println("Solde apres while : "
                + solde);

        System.out.println("-------------------");

        solde = 3000;

        System.out.println("Test avec do-while");

        do {

            System.out.println("Retrait effectue");
            solde = solde - retrait;

        } while (solde >= retrait);

        System.out.println("Solde apres do-while : "
                + solde);
    }
}
