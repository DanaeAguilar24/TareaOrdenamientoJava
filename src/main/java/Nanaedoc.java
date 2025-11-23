import java.util.Scanner;

public class Nanaedoc {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ordenar números");
            System.out.println("2. Ordenar cadenas");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            if (opcion == 1) {
                ordenarNumeros();
            } else if (opcion == 2) {
                ordenarCadenas();
            } else if (opcion == 3) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción inválida.");
            }

        } while (opcion != 3);
    }

    public static void ordenarNumeros() {
        System.out.print("¿Cuántos números deseas ingresar? ");
        int n = sc.nextInt();

        int[] numeros = new int[n];

        System.out.println("Ingresa los números:");
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }

        System.out.println("\nNúmeros ordenados:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void ordenarCadenas() {
        System.out.print("¿Cuántas cadenas deseas ingresar? ");
        int n = Integer.parseInt(sc.nextLine());

        String[] palabras = new String[n];

        System.out.println("Ingresa las palabras:");
        for (int i = 0; i < n; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (compararChar(palabras[j], palabras[j + 1]) > 0) {
                    String aux = palabras[j];
                    palabras[j] = palabras[j + 1];
                    palabras[j + 1] = aux;
                }
            }
        }

        System.out.println("\nPalabras ordenadas:");
        for (String p : palabras) {
            System.out.println(p);
        }
    }

    public static int compararChar(String a, String b) {

        char[] c1 = a.toLowerCase().toCharArray();
        char[] c2 = b.toLowerCase().toCharArray();

        int min = Math.min(c1.length, c2.length);

        for (int i = 0; i < min; i++) {
            if (c1[i] != c2[i]) {
                return c1[i] - c2[i];
            }
        }

        return c1.length - c2.length;
    }
}
