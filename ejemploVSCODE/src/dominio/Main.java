package dominio;
import java.util.Arrays;

public class Main {
   public static int n = 10;
   public static int [] memorizacion = new int [n+1] ;

 public static void main(String[] args) {

         for (int i = 0; i < memorizacion.length; i++) {
            memorizacion[i] = -1;
        }
    
        System.out.println("El resultado de T(" + n + ") es: " + Tribonacci.tribonacci(n, memorizacion));
 }
}

