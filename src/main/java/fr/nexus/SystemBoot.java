package fr.nexus;

public class SystemBoot {

    public static boolean checkAccess(int accreditationLevel) {
        if (accreditationLevel < 5) {
            System.out.println("Accès REFUSÉ (niveau " + accreditationLevel + ").");
            return false;
        } else {
            System.out.println("Accès VALIDÉ (niveau " + accreditationLevel + ").");
            return true;
        }
    }

    public static void printSteps() {
        String[] steps = {"Initialisation", "Connexion DB", "Nettoyage", "Export"};
        System.out.println("Étapes :");
        for (String s : steps) System.out.println(" - " + s);
    }
}