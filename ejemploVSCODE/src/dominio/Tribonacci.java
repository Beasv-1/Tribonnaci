package dominio;

public class Tribonacci {

    //T (n)= T (n-1) + T (n-2) + T (n-3)
    //T(0)=0, T(1)=1, T(2)=1
    public static int tribonacci(int n, int [] memorizacion){
       if (memorizacion[n] != -1)
            return memorizacion[n];
        if(n==0)
            return memorizacion[n] = 0;
        if (n==1 || n ==2)
            return memorizacion[n] = 1;
        memorizacion[n] = tribonacci(n-1, memorizacion) + tribonacci(n-2, memorizacion)+ tribonacci(n-3, memorizacion);

       return memorizacion[n];
    }
}