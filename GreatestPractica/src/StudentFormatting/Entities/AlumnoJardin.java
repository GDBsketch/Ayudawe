package StudentFormatting.Entities;
import StudentFormatting.Enums.POM;
import StudentFormatting.Utils.DefinirMaternal;

 final public class AlumnoJardin extends Persona {

    POM Mater_Pre;

    public AlumnoJardin(String nombre, String dni, POM mater_Pre) {
        super(nombre, dni);
        Mater_Pre = mater_Pre;
    }



}
