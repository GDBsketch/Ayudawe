package StudentFormatting.Utils;

import StudentFormatting.Entities.AlumnoJardin;
import StudentFormatting.Entities.AlumnoPrimaria;
import StudentFormatting.Entities.AlumnoSecundaria;
import StudentFormatting.Enums.POM;

import java.util.Scanner;

public class AlumnoUtils {


    public static AlumnoJardin alumnoJardinBuild()
    {
        //Creeas el codigo para crear al infante luego este metodo en el switch
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del alumno");
        String nombre = sc.nextLine();
        System.out.println("Introduce dni del alumno");
        String dni = sc.nextLine();
        POM pom = DefinirMaternal.definirMaternal();

        sc.close();
        return new AlumnoJardin(nombre, dni, pom );
    }

    public static AlumnoSecundaria secundariaBuild()
    {
        AlumnoSecundaria alumno;

        Scanner sc = new Scanner(System.in);
        String nombre = "Juan Perez";
        String dni = "2215152";
        boolean mayorDeEdad = verificarEdad.esMayorDeEdad();
        alumno = new AlumnoSecundaria(nombre, dni, mayorDeEdad);

        double aux = sc.nextDouble();
        alumno.agregarNota(aux);

        sc.close();
        return alumno;
    }

    public static AlumnoPrimaria primariaBuild()
    {
        AlumnoPrimaria alumno;
        Scanner sc = new Scanner(System.in);
        String nombre = "Juan Perez";
        String dni = "2215152";
        alumno = new AlumnoPrimaria(nombre, dni);

        double aux = sc.nextDouble();
        alumno.agregarNota(aux);

        sc.close();
        return alumno;
    }
}
