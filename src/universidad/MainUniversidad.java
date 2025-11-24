package universidad;

public class MainUniversidad {
    public static void main(String[] args) {

        // 1. Crear al menos 3 profesores y 5 cursos.
        Profesor prof1 = new Profesor("P1", "Ana Pérez", "Matemática");
        Profesor prof2 = new Profesor("P2", "Carlos López", "Programación");
        Profesor prof3 = new Profesor("P3", "María Gómez", "Física");

        Curso c1 = new Curso("C1", "Álgebra I");
        Curso c2 = new Curso("C2", "Programación I");
        Curso c3 = new Curso("C3", "Programación II");
        Curso c4 = new Curso("C4", "Física I");
        Curso c5 = new Curso("C5", "Estadística");

        // 2. Agregar profesores y cursos a la universidad.
        Universidad uni = new Universidad("UTN");
        uni.agregarProfesor(prof1);
        uni.agregarProfesor(prof2);
        uni.agregarProfesor(prof3);

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // 3. Asignar profesores a cursos
        uni.asignarProfesorACurso("C1", "P1");
        uni.asignarProfesorACurso("C4", "P3");
        uni.asignarProfesorACurso("C2", "P2");
        uni.asignarProfesorACurso("C3", "P2");
        uni.asignarProfesorACurso("C5", "P1");

        // 4. Listar cursos con su profesor y profesores con sus cursos.
        uni.listarCursos();
        uni.listarProfesores();

        // 5. Cambiar el profesor de un curso y verificar sincronización
        System.out.println("=== CAMBIAR PROFESOR DEL CURSO C3 A P3 ===");
        uni.asignarProfesorACurso("C3", "P3");
        uni.listarCursos();
        uni.listarProfesores();

        // 6. Remover un curso y confirmar que ya no aparece en la lista del profesor.
        System.out.println("=== ELIMINAR CURSO C5 ===");
        uni.eliminarCurso("C5");
        uni.listarCursos();
        uni.listarProfesores();

        // 7. Remover un profesor y dejar profesor = null en sus cursos.
        System.out.println("=== ELIMINAR PROFESOR P2 ===");
        uni.eliminarProfesor("P2");
        uni.listarCursos();
        uni.listarProfesores();

        // 8. Reporte: cantidad de cursos por profesor.
        uni.reporteCantidadCursosPorProfesor();
    }
}
