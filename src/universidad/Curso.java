package universidad;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; // puede ser null

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    // Método usado solo desde Profesor/Universidad para mantener sincronía
    void setProfesorInterno(Profesor profesor) {
        this.profesor = profesor;
    }

    public void setProfesor(Profesor nuevoProfesor) {
        if (this.profesor == nuevoProfesor) {
            return; // nada que hacer
        }

        // Quitar de la lista del profesor anterior
        if (this.profesor != null) {
            this.profesor.eliminarCursoInterno(this);
        }

        // Asignar el nuevo
        this.profesor = nuevoProfesor;

        // Agregar a la lista del nuevo profesor
        if (nuevoProfesor != null) {
            nuevoProfesor.agregarCursoInterno(this);
        }
    }

    public void mostrarInfo() {
        System.out.println("Código curso: " + codigo);
        System.out.println("Nombre: " + nombre);
        if (profesor != null) {
            System.out.println("Profesor: " + profesor.getNombre());
        } else {
            System.out.println("Profesor: (sin asignar)");
        }
    }
}
