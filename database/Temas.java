package database;

public class Temas {
    
    private Object[][] temas = {
        { "Miss Erika - Sociales", new String[] {
            "La Revolución Francesa",
            "Independencia de América Latina",
            "La Primera Guerra Mundial",
            "La Segunda Guerra Mundial",
            "La Guerra Fría",
            "Globalización y sus efectos sociales",
            "Sistemas políticos: democracia, dictadura y monarquía",
            "Derechos humanos fundamentales",
            "Movimientos sociales del siglo XX",
            "Organización de las Naciones Unidas (ONU)"
        }},
        { "Miss Jenifer - Inglés", new String[] {
            "Present Simple y Present Continuous",
            "Past Simple vs. Present Perfect",
            "Future Tenses (will, going to, present continuous)",
            "Comparatives and Superlatives",
            "Modal verbs (can, must, should, might)",
            "Vocabulary: daily routines and free time",
            "Vocabulary: traveling and directions",
            "Writing: formal vs. informal emails",
            "Listening practice: short conversations",
            "Reading comprehension strategies"
        }},
        { "Miss Javiera - Física General", new String[] {
            "Magnitudes físicas y unidades del SI",
            "Movimiento rectilíneo uniforme (MRU)",
            "Movimiento uniformemente acelerado (MUA)",
            "Leyes de Newton",
            "Trabajo y energía",
            "Conservación de la energía",
            "Cantidad de movimiento e impulso",
            "Movimiento circular y gravedad",
            "Ondas mecánicas (sonido)",
            "Electricidad básica (cargas, corriente, voltaje)"
        }},
        { "Prof. Jossue - Computación", new String[] {
            "Introducción a la computadora y sus partes",
            "Sistemas operativos (Windows/Linux)",
            "Organización de archivos y carpetas",
            "Procesadores de texto (Word)",
            "Hojas de cálculo (Excel)",
            "Presentaciones (PowerPoint)",
            "Internet y navegadores",
            "Correo electrónico",
            "Introducción a la programación (concepto de algoritmo)",
            "Seguridad informática básica"
        }},
        { "Prof. Jossue - Laboratorio", new String[] {
            "Normas de seguridad en el laboratorio",
            "Manejo de material de laboratorio",
            "Medición de masa, volumen y tiempo",
            "Uso del microscopio",
            "Preparación de soluciones simples",
            "Observación de reacciones químicas",
            "Filtración y separación de mezclas",
            "Medición de temperatura y calor",
            "Registro de resultados de experimentos",
            "Informe de laboratorio"
        }},
        { "Prof. Jossue - Sistemas", new String[] {
            "Concepto de hardware y software",
            "Clasificación de computadoras",
            "Arquitectura básica de un sistema informático",
            "Sistemas operativos y sus funciones",
            "Redes de computadoras (LAN, WAN, Internet)",
            "Dispositivos de almacenamiento",
            "Seguridad en sistemas informáticos",
            "Introducción a bases de datos",
            "Software de aplicación y utilitarios",
            "Virtualización y máquinas virtuales"
        }},
        { "Prof. Jonhy - Matemáticas", new String[] {
            "Números enteros y racionales",
            "Potencias y raíces",
            "Expresiones algebraicas",
            "Ecuaciones lineales",
            "Sistemas de ecuaciones",
            "Funciones y gráficas",
            "Proporciones y porcentajes",
            "Trigonometría básica",
            "Estadística descriptiva (media, moda, mediana)",
            "Probabilidad básica"
        }},
        { "Miss Jerico - Lengua", new String[] {
            "Comunicación y sus elementos",
            "Tipos de textos (narrativos, descriptivos, expositivos, argumentativos)",
            "Morfología: sustantivos, adjetivos, verbos",
            "Sintaxis básica: sujeto y predicado",
            "Reglas de acentuación",
            "Ortografía de la 'b', 'v', 'c', 's' y 'z'",
            "Lectura comprensiva",
            "Análisis literario de un cuento corto",
            "Figuras literarias básicas",
            "Redacción de ensayos breves"
        }},
        { "Miss Marta - Contabilidad", new String[] {
            "Concepto de contabilidad",
            "El patrimonio: activo, pasivo y capital",
            "La partida doble",
            "El ciclo contable",
            "Registro en el libro diario",
            "Registro en el libro mayor",
            "Balances de comprobación",
            "Estados financieros básicos",
            "Cuentas de gastos e ingresos",
            "Práctica de asientos contables"
        }},
        { "Miss Erika - Filosofía", new String[] {
            "Introducción a la filosofía",
            "Los presocráticos",
            "Sócrates y el método socrático",
            "Platón: teoría de las ideas",
            "Aristóteles: lógica y ética",
            "Filosofía medieval: Santo Tomás de Aquino",
            "Filosofía moderna: Descartes, empirismo, racionalismo",
            "Kant y la crítica de la razón",
            "Existencialismo: Sartre, Kierkegaard, Heidegger",
            "Ética contemporánea y dilemas morales"
        }}
    };

    public Object[][] getTemas() {
        return temas;
    }
}
