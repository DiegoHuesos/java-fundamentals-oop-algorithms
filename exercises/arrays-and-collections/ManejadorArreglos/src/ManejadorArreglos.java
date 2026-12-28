import java.util.Arrays;
public class ManejadorArreglos {
 /*
  * Diego Hernández Delgado
  * 176262
  * 27/10/2017
  *Clase para el manejo general de arreglos
  */

    public static double sumaArreglo(double[] valores, int n) {
        return Arrays.stream(valores, 0, n).sum();
    }

    public static double promedioArreglo(double[] valores, int n) {
        return Arrays.stream(valores, 0, n).average().orElse(Double.NaN);
    }

    public static int mayorArreglo(double[] valores, int n) {
        int mayor = -1;
        for (int i = 0; i < n; i++) {
            if (mayor == -1 || valores[i] > valores[mayor]) {
                mayor = i;
            }
        }
        return mayor;
    }

    public static int menorArreglo(double[] valores, int n) {
        int menor = -1;
        for (int i = 0; i < n; i++) {
            if (menor == -1 || valores[i] < valores[menor]) {
                menor = i;
            }
        }
        return menor;
    }

    public static int cuentaArribaParam(double[] valores, int n, double limite) {
        return (int) Arrays.stream(valores, 0, n).filter(valor -> valor > limite).count();
    }
}
