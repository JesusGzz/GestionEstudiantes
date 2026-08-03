/**
 * Clase derivada que representa a un estudiante de licenciatura.
 *
 * La palabra extends indica que esta clase hereda los atributos
 * y métodos públicos de la clase Estudiante.
 */
public class EstudianteLicenciatura extends Estudiante {

    // Atributos exclusivos de la clase derivada.
    private String carrera;
    private int semestre;

    /**
     * Constructor de EstudianteLicenciatura.
     */
    public EstudianteLicenciatura(
            String nombre,
            String matricula,
            int edad,
            double calificacion1,
            double calificacion2,
            String carrera,
            int semestre) {

        /*
         * super llama al constructor de la clase base Estudiante.
         * De esta forma se inicializan los atributos heredados.
         */
        super(nombre, matricula, edad, calificacion1, calificacion2);

        this.carrera = carrera;
        this.semestre = semestre;
    }

    /**
     * Método exclusivo de EstudianteLicenciatura.
     *
     * @return true cuando el estudiante está en séptimo semestre o superior
     */
    public boolean puedeRealizarServicioSocial() {
        return semestre >= 7;
    }

    /**
     * Sobrescribe el método mostrarInformacion de la clase base.
     */
    @Override
    public void mostrarInformacion() {

        System.out.println("=== ESTUDIANTE DE LICENCIATURA ===");

        /*
         * super.mostrarInformacion() ejecuta el método original
         * de la clase Estudiante.
         */
        super.mostrarInformacion();

        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);

        if (puedeRealizarServicioSocial()) {
            System.out.println("Servicio social: Puede realizarlo");
        } else {
            System.out.println("Servicio social: Todavía no puede realizarlo");
        }
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }
}
