package fr.nexus.erp;

import fr.nexus.SystemBoot;

public class Main {
    public static void main(String[] args) {
        int level = 6;
        if (args.length > 0) {
            try { level = Integer.parseInt(args[0]); } catch (Exception ignored) {}
        }

        if (!SystemBoot.checkAccess(level)) {
            System.out.println("Arrêt : accès refusé.");
            return;
        }

        SystemBoot.printSteps();
        DataEngine.runPipeline();
    }
}