
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 */

public class Bulletin {

    public static void main(String[] args) {

        String prenom = "Gontrance";
        int n = 9;

        double noteDevoir = 10 + n % 5;
        double noteTp = 12;
        double noteExamen = 5 + n;

        int absences = n % 7;
        
        System.out.println("Prenom : " + prenom);
        System.out.println("Valeur N : " + n);

        if (noteDevoir < 0 || noteDevoir > 20 ||
            noteTp < 0 || noteTp > 20 ||
            noteExamen < 0 || noteExamen > 20) {

            System.out.println("Note invalide : calcul impossible");

        } else {

            double moyenne = (noteDevoir + noteTp
                    + 2 * noteExamen) / 4;

            System.out.println("Note devoir : " + noteDevoir);
            System.out.println("Note TP : " + noteTp);
            System.out.println("Note examen : " + noteExamen);
            System.out.println("Moyenne : " + moyenne);
            System.out.println("Absences : " + absences);

            if (moyenne >= 10 && absences <= 5) {

                System.out.println("Decision : ADMIS");

                if (moyenne >= 16) {
                    System.out.println("Mention : Tres bien");
                } else if (moyenne >= 14) {
                    System.out.println("Mention : Bien");
                } else if (moyenne >= 12) {
                    System.out.println("Mention : Assez bien");
                } else {
                    System.out.println("Mention : aucune");
                }

            } else {
                System.out.println("Decision : AJOURNE");
            }
        }
    }
}
