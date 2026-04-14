package MetodosCifrado;

public class CifradoAtbash {
    public static String descripcion = " Consiste en reemplazar la primera letra por la última (A=Z), la segunda por la penúltima (B=Y), y así sucesivamente, funcionando sin claves y en espejo";

    public static String cifrar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        return procesarRecursivo(texto.toUpperCase(), 0);
    }


    private static String procesarRecursivo(String texto, int indice) {
        if (indice == texto.length()) {
            return "";
        }

        char actual = texto.charAt(indice);
        char transformado = transformarCaracter(actual);

        return transformado + procesarRecursivo(texto, indice + 1);
    }


    private static char transformarCaracter(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) ('Z' - (c - 'A'));
        }
        return c;
    }
}
