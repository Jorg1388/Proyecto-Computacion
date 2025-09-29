package control;

public class usuariosControl {

    String[][] usuarios = {
    {"jorch", "bicicleta"},
    {"prof.erika", "sociales"},
    {"prof.jenifer", "ingles"},
    {"prof.jossue", "compu"},
    {"prof.Jonhy", "matematicas"},
    {"prof.jericó", "lengua"},
    {"prof.marta", "contabilidad"},
    {"prof.javiera", "fisica"},
    {"prof.Kevyn", "expresion"},
    {"prof.flor", "deporte"}
};

    public boolean validacionDatos(String EntradaUsuario, String EntradaContrasenna) {

    for (int i = 0; i < usuarios.length; i++) {
    if (usuarios[i][0].equals(EntradaUsuario) && usuarios[i][1].equals(EntradaContrasenna)) {
        return true;
    }
}
    return true;
}
}



