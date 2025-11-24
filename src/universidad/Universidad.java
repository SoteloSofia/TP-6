package universidad;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public void agregarProfesor(Profesor p) {
        if (p != null) {
            profesores.add(p);
        }
    }

    public void agregarCurso(Curso c) {
        if (c != null) {
            cursos.add(c);
        }
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);

        if (curso == null || profesor == null) {
            System.out.println("No se encontró curso o profesor para la asignación.");
            return;
        }

        curso.setProfesor(profesor); // usa la lógica bidireccional
    }

    public void listarProfesores() {
        System.out.println("=== PROFESORES ===");
        for (Profesor p : profesores) {
            p.mostrarInfo();
            p.listarCursos();
            System.out.println("------------------------");
        }
    }

    public void listarCursos() {
        System.out.println("=== CURSOS ===");
        for (Curso c : cursos) {
            c.mostrarInfo();
            System.out.println("------------------------");
        }
    }

    public void eliminarCurso(String codigo) {
        Curso curso = buscarCursoPorCodigo(codigo);
        if (curso == null) return;

        // Romper relación con su profesor si la hubiera
        Profesor profesor = curso.getProfesor();
        if (profesor != null) {
            profesor.eliminarCursoInterno(curso);
        }

        cursos.remove(curso);
    }

    public void eliminarProfesor(String id) {
        Profesor profesor = buscarProfesorPorId(id);
        if (profesor == null) return;

        // Dejar profesor = null en los cursos que dictaba
        List<Curso> copiaCursos = new ArrayList<>(profesor.getCursos());
        for (Curso c : copiaCursos) {
            c.setProfesor(null);
        }

        profesores.remove(profesor);
    }

    public void reporteCantidadCursosPorProfesor() {
        System.out.println("=== REPORTE: CANTIDAD DE CURSOS POR PROFESOR ===");
        for (Profesor p : profesores) {
            System.out.println(p.getNombre() + ": " + p.getCursos().size() + " curso(s)");
        }
    }
}
