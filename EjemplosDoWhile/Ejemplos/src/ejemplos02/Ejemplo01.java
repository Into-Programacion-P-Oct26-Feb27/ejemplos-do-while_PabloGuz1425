/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = "";
        do {
            //informe = String.format("%s%d\n", informe, contador);
            //informe = String.format("%s%d\n", contador);
            suma = suma + contador;
            contador = contador + 1;
        } while (contador <= 10);
        informe = String.format("%sLa suma es: %d", informe, suma);
        System.out.printf("%s\n", informe);
    }

}
/*
1)En el codigo de la Linea 31, se guarda todo lo que se le a asignado a informe
siendo todos los numeros que muestra contador hasta el 10.

2)En cambio en la Linea 32, se muestra solo el ultimo digito de contador, siendo
este el 10, mas la suma de todos los contadores hasta el 10.
*/