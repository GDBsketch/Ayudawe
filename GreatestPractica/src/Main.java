import StudentFormatting.Entities.Persona;
import StudentFormatting.Utils.GestionAlumnos;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Persona> Alumnos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean active = true;

        while (active) {

            System.out.println("\n1)Menu Alumnos");


            int opcion = sc.nextInt();
            switch (opcion) {

                case 1:
                    
                    GestionAlumnos.menuCreateAlumno();


                    break;

                default:
                    System.out.println("\nEsa opcion no existe.");


            }


        }


    }
}