/**
 * Clase principal que corre el programa.
 */
public class Main {

    public static void main(String[] args) {

        /*
         * Se crea un objeto de la clase derivada
         * EstudianteLicenciatura.
         */
        EstudianteLicenciatura alumno1 = new EstudianteLicenciatura(
                "Panfilo Filomeno Arteaga Iribarguengoitia",
                "001",
                20,
                90,
                85,
                "Desarrollo de Software",
                7
        );

        /*
         * Se crea un objeto de la clase derivada
         * EstudiantePosgrado.
         */
        EstudiantePosgrado alumno2 = new EstudiantePosgrado(
                "Rigoberto Alakazam López Urundi",
                "002",
                19,
                65,
                70,
                "Maestría en Tecnologías de la Información",
                "Uso de aplicaciones educativas en el aprendizaje"
        );

        // Muestra la información del estudiante de licenciatura.
        alumno1.mostrarInformacion();

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println();

        // Muestra la información del estudiante de posgrado.
        alumno2.mostrarInformacion();

        System.out.println();
        System.out.println("=== PRUEBA DE MÉTODOS HEREDADOS ===");

        /*
         * Ambos objetos utilizan calcularPromedio(),
         * método heredado de la clase Estudiante.
         */
        System.out.printf(
                "Promedio de %s: %.2f%n",
                alumno1.getNombre(),
                alumno1.calcularPromedio()
        );

        System.out.printf(
                "Promedio de %s: %.2f%n",
                alumno2.getNombre(),
                alumno2.calcularPromedio()
        );

        System.out.println();
        System.out.println("=== PRUEBA DE MÉTODOS EXCLUSIVOS ===");

        /*
         * Se llama al método exclusivo de
         * EstudianteLicenciatura.
         */
        if (alumno1.puedeRealizarServicioSocial()) {
            System.out.println(
                    alumno1.getNombre()
                            + " puede realizar el servicio social."
            );
        } else {
            System.out.println(
                    alumno1.getNombre()
                            + " todavía no puede realizar el servicio social."
            );
        }

        /*
         * Se llama al método exclusivo de
         * EstudiantePosgrado.
         */
        alumno2.mostrarInvestigacion();
    }
}