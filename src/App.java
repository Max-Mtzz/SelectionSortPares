import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        SelectionSort selection = new SelectionSort();

        System.out.print("¿Cuantos números desea agregar? ");
        int size = leer.nextInt();

        //Pedimos y almacenamos los valores
        int[] valores = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Ingresa el valor: ");
            valores[i] = leer.nextInt();
        }

        System.out.println("Arreglo Original: "+Arrays.toString(valores));
        selection.sort(valores);

        //Creamos contadores vacios de pares e impares
        int par = 0;
        int impar = 0;

        //Para cada numero en valores evaluamos si es par o imparr y almacenamos en el contador
        for (int num : valores) {
            if (num % 2 == 0) {
                par++;
            }else{
                impar++;
            }
        }

        //Creamos nuevos arreglos donde pasamos los numeros imapres y pares
        int[] pares = new int[par];
        int[] impares = new int[impar];

        //inicializamos esos arreglos en 0
        int indexPar = 0;
        int indexImpar = 0;

        //Ahora para cada numero en valores si es par se agrega el valor al indexPar y se incrementa
        for (int num : valores) {
            if (num % 2 == 0) {
                pares[indexPar++] = num;
            }else{
                //Si es impar se almacena el valor en impares y se incrementa el index
                impares[indexImpar++] = num;
            }
        }

        //Ordenamos e imprimimos
        System.out.print("Pares ");
        selection.sort(pares);
        System.out.print("Impares ");
        selection.sort(impares);
    }
}
