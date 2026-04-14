import MetodosCifrado.*;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean salir = false;

            while (!salir) {
                mostrarMenu();
                int opcion = leerOpcion(sc);

                if (opcion == 0) {
                    salir = true;
                    System.out.println("\n¡Hasta luego!");
                    break;
                }

                System.out.print("\n➤ Ingrese el texto a procesar: ");
                String texto = sc.nextLine();

                procesarCifrado(opcion, texto, sc);
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("   SISTEMA DE CIFRADO EXPERTO   ");
        System.out.println("=".repeat(30));
        System.out.println("1) Cifrado César");
        System.out.println("2) Cifrado Atbash");
        System.out.println("3) Cifrado Vigenère");
        System.out.println("4) Cifrado Rail Fence");
        System.out.println("5) Cifrado PlayFair");
        System.out.println("0) Salir");
        System.out.print("➤ Seleccione una opción: ");
    }

    private static int leerOpcion(Scanner sc) {
        try {
            int opcion = Integer.parseInt(sc.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void procesarCifrado(int opcion, String texto, Scanner sc) {
        System.out.println("\n--- RESULTADO ---");
        String resultado;
        switch (opcion) {
            case 1:
                System.out.println(CifradoCesar.descripcion);
                System.out.print("Escriba el valor de desplazamiento: ");
                int desplazamiento = Integer.parseInt(sc.nextLine());
                resultado = CifradoCesar.cifrar(texto, desplazamiento);
                System.out.println("Texto Cifrado: " + resultado);
                break;

            case 2 :
                System.out.println(CifradoAtbash.descripcion);
                resultado = CifradoAtbash.cifrar(texto);
                System.out.println("Texto Cifrado: " + resultado);
                break;
            case 3:
                System.out.println(CifradoVigenere.descripcion);
                System.out.println("Cifrado Vigenère ejecutado...");
                break;
            case 4:
                System.out.println(CifradoRailFence.descripcion);
                System.out.println("Cifrado Rail Fence ejecutado...");
                break;
            case 5:
                System.out.println(CifradoPlayFair.descripcion);
                System.out.println("Cifrado PlayFair ejecutado...");
                break;
            default:
                System.out.println("⚠️ Opción no válida. Intente de nuevo.");
                break;
        }
        System.out.println("-".repeat(17));
    }
}