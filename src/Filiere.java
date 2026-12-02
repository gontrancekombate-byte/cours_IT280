
/*
 * Nom : KOMBATE
 * Prenom : Gontrance
 * Valeur personnelle N : 9
 * Filiere : IG
 */

public class Filiere {

    public static void main(String[] args) {

        String codeFiliere = "IG";

        switch (codeFiliere) {

            case "GL" -> System.out.println("Genie Logiciel");

            case "CS" -> System.out.println("Cybersecurite");

            case "IA" -> System.out.println("Intelligence Artificielle");

            case "IG" -> System.out.println("Informatique de Gestion");

            case "DWM" -> System.out.println("Developpement Web et Mobile");

            case "WIM" -> System.out.println("Web et Internet Mobile");

            case "RSS" -> System.out.println("Reseaux et Systemes de Securite");

            case "SD" -> System.out.println("Science des Donnees");

            default -> System.out.println("Filiere inconnue : " + codeFiliere);
        }
    }
}
