package StudentFormatting.Utils;

import StudentFormatting.Entities.AlumnoSecundaria;
import StudentFormatting.Entities.Persona;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionAlumnos extends Persona {

    public static void menuCreateAlumno() {
        int opcion;
        Scanner sc = new Scanner(System.in);
        boolean active = true;

        ArrayList<Persona> Alumnos = new ArrayList<>();

        while (active) {

            System.out.println("\n1) Crear Alumno de jardin.");
            System.out.println("\n2) Crear Alumno de primaria.");
            System.out.println("\n3) Crear Alumno de secundaria.");
            System.out.println("\n4) Aniadir nota Alumno.");
            System.out.println("\n0) Salir.");

            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {

                case 1:

                    Alumnos.add(AlumnoUtils.alumnoJardinBuild());

                    break;

                case 2:

                    Alumnos.add(AlumnoUtils.primariaBuild());

                    break;

                case 3:

                    Alumnos.add(AlumnoUtils.secundariaBuild());

                    break;

                case 0:
                    active = false;
                    break;

                default:

                    System.out.println("Esa opcion no existe.");
                    break;


            }
        }
    }
}




