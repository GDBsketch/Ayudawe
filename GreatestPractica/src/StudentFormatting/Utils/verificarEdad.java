package StudentFormatting.Utils;

import java.util.Scanner;

public class verificarEdad {

    public static boolean esMayorDeEdad() {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿El alumno es mayor de edad? (true/false): ");
        boolean respuesta = sc.nextBoolean();
        return respuesta;
    }
}
