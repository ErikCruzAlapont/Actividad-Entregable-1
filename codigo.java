/**
 * Clase Test
 * 
 * Este programa busca el número mayor dentro de un array
 * y comprueba si el número se repite más de una vez, en caso de que se repita más de una vez, 
 * saldrá por pantalla el mensaje "OK", y si no se repite saldrá el mensaje "NO".
 */
public class segundoEjercicio {

    /**
     * Método principal del programa.
     * 
     * @param args argumentos de la línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {

        // Array de números enteros
        int[] numeros = {3, 6, 1, 8, 4, 1};

        // Variable para guardar el número mayor
        int maximo = numeros[0];

        // Variable para contar cuántas veces aparece el máximo
        int contador = 0;

        // Bucle para encontrar el valor máximo del array
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
        }

        // Bucle para contar cuántas veces aparece el valor máximo
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == maximo) {
                contador++;
            }
        }

        // Comprobación final y salida por pantalla
        if (contador > 1) {
            System.out.println("OK");
        } else {
            System.out.println("NO");
        }
    }
}


