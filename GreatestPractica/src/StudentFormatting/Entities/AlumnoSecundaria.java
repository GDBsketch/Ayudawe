package StudentFormatting.Entities;

import StudentFormatting.Interfaces.ManipularNotas;

import java.util.Scanner;

final public class AlumnoSecundaria extends Persona implements ManipularNotas {

    private double[] notas;
    private boolean mayorDeEdad;
    int ultimoIndice = 0;
    public AlumnoSecundaria() {
        this.notas = new double[10];
    }

    public AlumnoSecundaria(String nombre, String dni, boolean mayorDeEdad) {
        super(nombre, dni);
        this.mayorDeEdad = mayorDeEdad;
        this.notas = new double[10];
    }

    public boolean isMayorDeEdad() {
        return mayorDeEdad;
    }

    public void setMayorDeEdad(boolean mayorDeEdad) {
        this.mayorDeEdad = mayorDeEdad;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    @Override
    public void agregarNota (double nota) {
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

