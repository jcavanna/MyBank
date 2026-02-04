
import java.util.Scanner;

/**
 * @author Cavanna, Corti.
 * 
 * Funcion para juego del ahorcado. 
 * 
 * @return True=No borra los datos del usuario. Fasle=Borra los datos del usuario.
 */

public class txt {

    public static boolean main() { 

        Scanner sc = new Scanner(System.in);

        String palabraSec = "logaritmos";
        int intentosMax = 6;
        boolean palabraAdivinada = false;

        char[] letrasAdivinadas = new char[palabraSec.length()];
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] = '_';
        }

        while (!palabraAdivinada && intentosMax != 0) {

            System.out.println("Palabra a adivinar: " + String.valueOf(letrasAdivinadas));
            System.out.println("Intentos disponibles: " + intentosMax);
            System.out.println();

            System.out.print("Ingresa una letra: ");
            char letter = Character.toLowerCase(sc.next().charAt(0));

            boolean letraCorrecta = false;

            for (int i = 0; i < palabraSec.length(); i++) {
                if (palabraSec.charAt(i) == letter) {
                    letrasAdivinadas[i] = letter;
                    letraCorrecta = true;
                }
            }

            if (!letraCorrecta) {
                System.out.println(" Letra incorrecta!");
                intentosMax--;
                mostrarDibujo(intentosMax);
            } else {
                System.out.println(" Letra correcta!");
            }

            System.out.println("========================================\n");

            if (intentosMax == 0) {
                System.out.println(" Perdiste! Todos los datos del banco fueron eliminados.");
                return false;
            }
            if (String.valueOf(letrasAdivinadas).equals(palabraSec)) {
                palabraAdivinada = true;
                System.out.println(" Acertaste. La palabra es '" + palabraSec + "'." );
                return true;
            }
        }

        sc.close();
        return false;
    }

    // ==============================
    // MÉTODO PARA DIBUJAR EL AHORCADO
    // ==============================
    /**
     * Método mostrarDibujo Dibuja ,conforme avance el juego, la "vida" que le queda al usuario para adivinar la palabra.
     *
     * @param intentosRestantes Intentos que le quedan al usuario para adivinar la palabra.
     */
    public static void mostrarDibujo(int intentosRestantes) {
        switch (intentosRestantes) {
            case 6:
                System.out.println("""
                    +---+
                    |   |
                        |
                        |
                        |
                        |
                    ========
                """);
                break;
            case 5:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                        |
                        |
                        |
                    ========
                """);
                break;
            case 4:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                    |   |
                        |
                        |
                    ========
                """);
                break;
            case 3:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                   /|   |
                        |
                        |
                    ========
                """);
                break;
            case 2:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                   /|\\  |
                        |
                        |
                    ========
                """);
                break;
            case 1:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                   /|\\  |
                   /    |
                        |
                    ========
                """);
                break;
            case 0:
                System.out.println("""
                    +---+
                    |   |
                    O   |
                   /|\\  |
                   / \\  |
                        |
                    ========
                """);
                break;
        }
    }
}
