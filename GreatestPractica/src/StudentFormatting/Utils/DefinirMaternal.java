package StudentFormatting.Utils;

import java.util.Scanner;

import StudentFormatting.Enums.POM;

public class DefinirMaternal {

    public static POM definirMaternal() {
        Scanner sc = new Scanner(System.in);
        boolean activate = true;
        POM aux = null;
        System.out.println("Es el alumno de jardin maternal o preescolar?");
        System.out.println("1. Preescolar");
        System.out.println("2. Maternal");

        while (true) {
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    return POM.PREESCOLAR;

                case 2:
                    return POM.MATERNAL;

                default:
                    System.out.println("\nOpcion no valida");
                    break;
            }
        }
    }
}
