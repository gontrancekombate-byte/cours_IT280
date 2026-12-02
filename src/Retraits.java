
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 */

public class Retraits {

    public static void main(String[] args) {

        int n = 9;

        int solde = 20000 + n * 1000;
        int retrait = 7000;
        int nombreRetraits = 0;

        do {

            solde = solde - retrait;
            nombreRetraits++;

            System.out.println("Solde restant : "
                    + solde + " FCFA");

        } while (solde >= retrait);

        System.out.println("Nombre de retraits : "
                + nombreRetraits);

        System.out.println("Solde final : "
                + solde + " FCFA");
    }
}
