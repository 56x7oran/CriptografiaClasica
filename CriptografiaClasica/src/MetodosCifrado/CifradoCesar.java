package MetodosCifrado;

public class CifradoCesar {

    public static String descripcion = "El metodo cesar es un método de encriptación simple que consiste en " +
            "desplazar cada letra del alfabeto un número fijo de posiciones, usado " +
            "históricamente por Julio César para enviar mensajes confidenciales";

    public static String cifrar(String texto, int desplazamiento) {
        return cifrarRec(texto, desplazamiento, 0);
    }

    private static String cifrarRec(String texto, int desplazamiento, int indice) {

        if (indice >= texto.length()) {
            return "";
        }

        char caracter = texto.charAt(indice);
        char resultadoChar;

        if (Character.isLetter(caracter)) {
            char base = Character.isUpperCase(caracter) ? 'A' : 'a';
            resultadoChar = (char) ((caracter - base + desplazamiento) % 26 + base);
        } else {
            resultadoChar = caracter; // mantiene espacios y símbolos
        }

        return resultadoChar + cifrarRec(texto, desplazamiento, indice + 1);
    }

    public static String descifrar(String texto, int desplazamiento) {
        return cifrar(texto, 26 - (desplazamiento % 26));
    }
}
