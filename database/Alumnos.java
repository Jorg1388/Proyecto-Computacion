package database;

import java.util.Arrays;

public class Alumnos {

    private Object[][] datos = { 
        // Computación (25 alumnos)
        {"Ana", 16, "Femenino", "Computación"},
        {"Luis", 17, "Masculino", "Computación"},
        {"María", 18, "Femenino", "Computación"},
        {"Carlos", 16, "Masculino", "Computación"},
        {"Sofía", 17, "Femenino", "Computación"},
        {"Diego", 18, "Masculino", "Computación"},
        {"Lucía", 16, "Femenino", "Computación"},
        {"Jorge", 17, "Masculino", "Computación"},
        {"Camila", 18, "Femenino", "Computación"},
        { "Ricardo", 16, "Masculino", "Computación"},
        { "Daniela", 17, "Femenino", "Computación"},
        { "Fernando", 18, "Masculino", "Computación"},
        { "Valeria", 16, "Femenino", "Computación"},
        { "Esteban", 17, "Masculino", "Computación"},
        { "Marta", 18, "Femenino", "Computación"},
        { "Pedro", 16, "Masculino", "Computación"},
        { "Andrea", 17, "Femenino", "Computación"},
        { "José", 18, "Masculino", "Computación"},
        { "Elena", 16, "Femenino", "Computación"},
        { "Tomás", 17, "Masculino", "Computación"},
        { "Laura", 18, "Femenino", "Computación"},
        { "Héctor", 16, "Masculino", "Computación"},
        { "Natalia", 17, "Femenino", "Computación"},
        { "Francisco", 18, "Masculino", "Computación"},
        { "Paola", 16, "Femenino", "Computación"},

        //Biológicas (25 alumnos)
        { "Andrés", 17, "Masculino", "Biológicas"},
        { "Diana", 18, "Femenino", "Biológicas"},
        { "Roberto", 16, "Masculino", "Biológicas"},
        { "Gabriela", 17, "Femenino", "Biológicas"},
        { "Sebastián", 18, "Masculino", "Biológicas"},
        { "Karina", 16, "Femenino", "Biológicas"},
        { "Rodrigo", 17, "Masculino", "Biológicas"},
        { "Patricia", 18, "Femenino", "Biológicas"},
        { "Felipe", 16, "Masculino", "Biológicas"},
        { "Isabel", 17, "Femenino", "Biológicas"},
        { "Mauricio", 18, "Masculino", "Biológicas"},
        { "Julia", 16, "Femenino", "Biológicas"},
        { "Oscar", 17, "Masculino", "Biológicas"},
        { "Claudia", 18, "Femenino", "Biológicas"},
        { "Marco", 16, "Masculino", "Biológicas"},
        { "Rebeca", 17, "Femenino", "Biológicas"},
        { "Pablo", 18, "Masculino", "Biológicas"},
        { "Vanessa", 16, "Femenino", "Biológicas"},
        { "Alejandro", 17, "Masculino", "Biológicas"},
        { "Liliana", 18, "Femenino", "Biológicas"},
        { "Iván", 16, "Masculino", "Biológicas"},
        { "Renata", 17, "Femenino", "Biológicas"},
        { "Sergio", 18, "Masculino", "Biológicas"},
        { "Noemí", 16, "Femenino", "Biológicas"},
        { "Emilio", 17, "Masculino", "Biológicas"},

        //Perito (25 alumnos)
        { "Raúl", 18, "Masculino", "Perito"},
        { "Silvia", 16, "Femenino", "Perito"},
        { "Miguel", 17, "Masculino", "Perito"},
        { "Erika", 18, "Femenino", "Perito"},
        { "Javier", 16, "Masculino", "Perito"},
        { "Verónica", 17, "Femenino", "Perito"},
        { "Arturo", 18, "Masculino", "Perito"},
        { "Adriana", 16, "Femenino", "Perito"},
        { "Rafael", 17, "Masculino", "Perito"},
        { "Monica", 18, "Femenino", "Perito"},
        { "Eduardo", 16, "Masculino", "Perito"},
        { "Teresa", 17, "Femenino", "Perito"},
        { "Alberto", 18, "Masculino", "Perito"},
        { "Rosa", 16, "Femenino", "Perito"},
        { "Manuel", 17, "Masculino", "Perito"},
        { "Carmen", 18, "Femenino", "Perito"},
        { "Antonio", 16, "Masculino", "Perito"},
        { "Beatriz", 17, "Femenino", "Perito"},
        { "Victor", 18, "Masculino", "Perito"},
        { "Alicia", 16, "Femenino", "Perito"},
        { "Enrique", 17, "Masculino", "Perito"},
        { "Margarita", 18, "Femenino", "Perito"},
        { "Joaquín", 16, "Masculino", "Perito"},
        { "Dolores", 17, "Femenino", "Perito"},
        { "Guillermo", 18, "Masculino", "Perito"},

        //Diseño (25 alumnos)
        { "Marcela", 16, "Femenino", "Diseño"},
        { "Humberto", 17, "Masculino", "Diseño"},
        { "Gloria", 18, "Femenino", "Diseño"},
        { "César", 16, "Masculino", "Diseño"},
        { "Olivia", 17, "Femenino", "Diseño"},
        { "Federico", 18, "Masculino", "Diseño"},
        { "Ximena", 16, "Femenino", "Diseño"},
        { "Leonardo", 17, "Masculino", "Diseño"},
        { "Paulina", 18, "Femenino", "Diseño"},
        { "Hugo", 16, "Masculino", "Diseño"},
        { "Susana", 17, "Femenino", "Diseño"},
        { "Gerardo", 18, "Masculino", "Diseño"},
        { "Aurora", 16, "Femenino", "Diseño"},
        { "Raquel", 17, "Femenino", "Diseño"},
        { "Salvador", 18, "Masculino", "Diseño"},
        { "Lorena", 16, "Femenino", "Diseño"},
        { "Rogelio", 17, "Masculino", "Diseño"},
        { "Miriam", 18, "Femenino", "Diseño"},
        { "Octavio", 16, "Masculino", "Diseño"},
        { "Yolanda", 17, "Femenino", "Diseño"},
        { "Agustín", 18, "Masculino", "Diseño"},
        { "Brenda", 16, "Femenino", "Diseño"},
        { "Feliciano", 17, "Masculino", "Diseño"},
        { "Nadia", 18, "Femenino", "Diseño"},
        { "Ulises", 16, "Masculino", "Diseño"}
    };

    public Object[][] getDatos() {
        return datos;
    }

    public Object[][] getAlumnosPorCarrera(String carrera) {
        return Arrays.stream(datos)
                 .filter(d -> d[3].equals(carrera))
                 .toArray(Object[][]::new);
}
}