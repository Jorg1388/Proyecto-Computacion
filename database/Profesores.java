package database;

public class Profesores {
    
    private static final Object[][] profesores = { 
        {"Miss Erika", "Sociales"},
        {"Miss Jenifer", "Inglés"},
        {"Miss Javiera", "Física General"},
        {"Prof. Jossue", "Computación"},
        {"Prof. Jossue", "Laboratorio"},
        {"Prof. Jossue", "Sistemas"},
        {"Prof. Jonhy", "Matemáticas"},
        {"Miss Jerico", "Lengua"},
        {"Miss Marta", "Contabilidad"},
        {"Miss Erika", "Filosofía"}
    };

    public static Object[][] getProfesores() {
        return profesores;
    }
}
