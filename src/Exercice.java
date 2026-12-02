public class Exercice {

    public static int recette(int[] ventes) {
        int total = 0;

        for (int vente : ventes) {
            total = total + vente;
        }

        return total;
    }

    public static boolean objectifAtteint(int total) {
        return total >= 3000;
    }

    public static void main(String[] args) {

        int[] lundi = {850, 1200, 600, 1500};

        int resultat = recette(lundi);

        System.out.println("Recette : " + resultat + " FCFA");
        System.out.println("Objectif atteint : " + objectifAtteint(resultat));
    }
}