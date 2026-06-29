/**
 * Clase principal que corre el programa.
 */
public class Main {

    public static void main(String[] args) {

        // Creamos dos objetos con el constructor de la clase estudiante
        Estudiante alumno1 = new Estudiante(
                "Panfilo Filomeno Arteaga Iribarguengoitia",
                "001",
                20,
                90,
                85
        );

        Estudiante alumno2 = new Estudiante(
                "Rigoberto Alakazam López Urundi",
                "002",
                19,
                65,
                70
        );

        // Muestra la información de los estudiantes
        alumno1.mostrarInformacion();
        alumno2.mostrarInformacion();

    }

}
