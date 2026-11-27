package cl.aiep.eclipsecodetutor;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Catálogo de errores explicados en español. Cada entrada se activa si el mensaje del compilador coincide con su patrón. */
public final class Catalogo {
    private Catalogo() {}

    public static final class Entrada {
        public final String id, nombre, que, malo, bueno; public final List<String> pasos; final Pattern patron;
        Entrada(String id, String nombre, String regex, String que, List<String> pasos, String malo, String bueno) {
            this.id=id; this.nombre=nombre; this.patron=Pattern.compile(regex); this.que=que; this.pasos=pasos; this.malo=malo; this.bueno=bueno; }
        /** Rellena %1, %3, %5... con los grupos que encontró el patrón. */
        public String rellenar(String texto, Matcher m) {
            for (int i = 1; i <= m.groupCount(); i++) { String g = m.group(i); texto = texto.replace("%" + i, g == null ? "" : g); }
            return texto; }
    }

    public static final List<Entrada> ENTRADAS = List.of(
        new Entrada("E1", "Falta el punto y coma", "(?is)(syntax error|error de sintaxis).*(insert|inserte).*\";\"",
            "Java necesita un punto y coma (;) al final de cada instrucción. Aquí falta uno, y por eso el compilador se confunde.",
            List.of("Mira la línea marcada con el error, o la línea justo antes.", "Al final de la instrucción, escribe un punto y coma (;).", "Guarda el archivo (Ctrl+S). La línea roja debería desaparecer."),
            "int edad = 15", "int edad = 15;"),
        new Entrada("E2", "Variable no declarada", "(?is)^\\s*(\\w+)\\s+(cannot be resolved to a variable|cannot be resolved|no se puede resolver como una variable|no se puede resolver como variable|no se puede resolver)",
            "Usaste el nombre «%1» pero Java no sabe qué es, porque nunca lo creaste (no lo «declaraste»).",
            List.of("Revisa que «%1» esté bien escrito, con las mismas mayúsculas y minúsculas.", "Si no existe, créalo antes de usarlo, indicando su tipo. Por ejemplo: int %1 = 0;", "Si lo creaste dentro de otro bloque { }, muévelo para que esté disponible donde lo usas."),
            "total = 5;", "int total = 5;"),
        new Entrada("E3", "Tipos incompatibles", "(?is)(type mismatch|discrepancia de tipos).*?(from|de)\\s+(\\w+)\\s+(to|a)\\s+(\\w+)",
            "Intentas guardar un valor de tipo «%3» en algo de tipo «%5», y Java no los mezcla solo.",
            List.of("Mira qué tipo tiene el valor (%3) y qué tipo tiene la variable (%5).", "Cambia el tipo de la variable para que coincida con el valor, o cambia el valor.", "Si necesitas convertir (por ejemplo de texto a número), usa un método de conversión como Integer.parseInt(...)."),
            "int edad = \"quince\";", "int edad = 15;"),
        new Entrada("E4", "Falta el return", "(?is)(must return a result of type|debe devolver un resultado)",
            "Este método dice que va a entregar un resultado, pero hay un camino en que termina sin entregar nada.",
            List.of("Revisa el método: debe terminar siempre con return seguido de un valor del tipo indicado.", "Si hay un if, comprueba que todos los caminos (también el else) terminen con return.", "Guarda el archivo (Ctrl+S) y mira que el error se quite."),
            "int doble(int n) {\n    int r = n * 2;\n}", "int doble(int n) {\n    int r = n * 2;\n    return r;\n}"),
        new Entrada("E5", "Llave sin cerrar", "(?is)(syntax error|error de sintaxis).*(insert|inserte).*\"\\}\"",
            "Abriste una llave { pero no la cerraste con }. Java llegó al final del archivo esperando que la cerraras.",
            List.of("Cuenta las llaves: cada { debe tener su } correspondiente.", "Busca el bloque (clase, método, if o for) que quedó abierto.", "Agrega la llave } donde termina ese bloque y guarda (Ctrl+S)."),
            "public static void main(String[] args) {\n    System.out.println(\"Hola\");\n", "public static void main(String[] args) {\n    System.out.println(\"Hola\");\n}")
    );
}
