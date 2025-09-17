package StudentFormatting.Entities;

import StudentFormatting.Interfaces.ManipularNotas;

import java.util.Scanner;

final public class AlumnoPrimaria extends Persona implements ManipularNotas {

    private static int numAlumnos = 0;
    private double[] notas;
    private int ultimoIndice = 0;

    public AlumnoPrimaria() {
        this.numAlumnos = numAlumnos + 1;
        this.notas = new double[10];
    }


    public AlumnoPrimaria(String nombre, String dni) {
        super(nombre, dni);
        this.notas = new double[10];
        this.numAlumnos = numAlumnos + 1;
    }


    @Override
    public void agregarNota(double nota) {

        if (ultimoIndice < notas.length) {
            notas[ultimoIndice] = nota;

            ultimoIndice++;
        }
    }
        @Override
        public void mostarNotas () {
            for (double aux : notas) {
                int i = 0;
                System.out.println("Nota" + i + aux);
                i++;
            }
        }
    }

