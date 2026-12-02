
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 */

public class Recus {

    public static void main(String[] args) {

        int n = 9;
        int total = 0;

        for (int i = 1; i <= n; i++) {

            int montant = 500 * i;

            System.out.println("Recu n° " + i
                    + " : " + montant + " FCFA");

            total += montant;
        }

        System.out.println("Total des recus : "
                + total + " FCFA");
    }
}
