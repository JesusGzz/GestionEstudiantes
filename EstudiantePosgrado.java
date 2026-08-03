/**
 * Clase derivada que representa a un estudiante de posgrado.
 */
public class EstudiantePosgrado extends Estudiante {

    // Atributos exclusivos de la clase derivada.
    private String programa;
    private String temaInvestigacion;

    /**
     * Constructor de EstudiantePosgrado.
     */
    public EstudiantePosgrado(
            String nombre,
            String matricula,
            int edad,
            double calificacion1,
            double calificacion2,
            String programa,
            String temaInvestigacion) {

        // Llama al constructor de la clase base.
        super(nombre, matricula, edad, calificacion1, calificacion2);

        this.programa = programa;
        this.temaInvestigacion = temaInvestigacion;
    }

    /**
     * Sobrescribe el criterio de aprobación de la clase base.
     *
     * Para los estudiantes de posgrado se requiere un promedio
     * mínimo de 80.
     */
    @Override
    public boolean aprobo() {
        return calcularPromedio() >= 80;
    }

    /**
     * Método exclusivo de EstudiantePosgrado.
     */
    public void mostrarInvestigacion() {
        System.out.println("Tema de investigación: " + temaInvestigacion);
    }

    /**
     * Sobrescribe el método mostrarInformacion.
     */
    @Override
    public void mostrarInformacion() {

        System.out.println("=== ESTUDIANTE DE POSGRADO ===");

        /*
         * Se reutiliza el método de la clase base.
         * Al ejecutarlo, el método aprobo() utilizado será el
         * sobrescrito en esta clase.
         */
        super.mostrarInformacion();

        System.out.println("Programa de posgrado: " + programa);
        mostrarInvestigacion();
    }

    public String getPrograma() {
        return programa;
    }

    public String getTemaInvestigacion() {
        return temaInvestigacion;
    }
}
