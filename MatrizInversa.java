package Proyecto_de_Matriz_Inversa;
import  java.util.Scanner;
public class MatrizInversa {
    //calculo de la matriz inversa por el metodo de Cofactores
    
    /*
     Que tenga un menupara que no solo calcule la matriz y ya
     Verificar que la matriz sea cuadrada 
     Calcular el determinante, si es 0 no tiene inversas
     Calculala la matriz de cofactores o adjunta 
     transponer la matriz de cofacores para obtener la adjunta
     Divide cada elemento por el detemriante para obtener la inversa
     */

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int opcion;
        while(true){
            System.out.println("\n Menu principal");
            System.out.println("Seleccione una de las siguientes opciones ");
            System.out.println("1. Calcular la inversa de una matriz por metodo de Cofactores");
            System.out.println("2. Salir");
            System.out.print("Seleccione la opcion indicada:");
            opcion = sc.nextInt();

            switch(opcion){
                case 1:
                    double matriz [][] = ingresar_matriz();
                    System.out.println("Matriz Orginal:");
                    mostrarMatriz(matriz);
                    double[][] inversa = inversa(matriz);
                    System.out.println("\nMatriz Inversa: ");
                    mostrarMatriz(inversa);
                    break;

                case 2:
                    System.out.println("Hasta luego");
                    return;
                
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }

    // calcula la matriz
    public static double[][] ingresar_matriz(){
          //Pedimos el tamaño de la matriz de nXn
        Scanner sc = new Scanner(System.in);
        System.out.println("Hola, me puede dar el tamaño de la matriz a la cual se la va a calcular invversa:");
        int tamaño = sc.nextInt();
        double [][] matriz = new double [tamaño][ tamaño];

        // llenamos la matriz 
        for (int i= 0; i <tamaño;i++){
            for(int j = 0;j<tamaño;j++){
                System.out.print("Me puede dar el elemento [ "+i+" ][ "+j+" ]: ");
                matriz[i][j]=sc.nextDouble();
            }
        }

        return matriz;
    }

    //Calculamos el determinate
    public static double determinante(double[][] matriz) {
        int n = matriz.length;
        if (n==1){
            return matriz[0][0];
        }
        if (n==2){
            return (matriz[0][0] * matriz[1][1]) - (matriz[0][1]*matriz[1][0]);
        }
        double det = 0;
        for(int i = 0; i < n;i++){
            det = det + Math.pow(-1,i) * matriz[0][i]*determinante(menor(matriz,0,i));
        }
        return det;
    }
    //Obtener el menor de la matriz al elimiar fila i y columna j
    public static double [][] menor(double[][] matriz, int fila, int columna){
        int n = matriz.length;
        double[][] menor = new double [n-1][n-1];
        int r = 0;
        for (int i = 0;i<n;i++){
            if (i == fila){
                continue;
            }
            int c = 0;
            for(int j = 0;j<n;j++){
                if(j == columna){
                    continue;
                }
                menor[r][c] = matriz[i][j];
                c++;
            }
            r++;
        }
        return menor;
    }

    //Calcula la matriz de cofactores 
    public static double[][] cofactores(double [][] matriz){
        int n = matriz.length;
        double[][] cofactores = new double[n][n];
        for(int i = 0;i <n; i++){
            for(int j= 0;j<n;j++){
                double detMenor= determinante(menor(matriz,i,j));
                cofactores[i][j]= Math.pow(-1,i+j) * detMenor;
            }
        }
        return cofactores;
    }
    //Transponer una matriz
    public static double[][] transponer(double[][]matriz){
        int n = matriz.length;
        double [][] transpuesta = new double [n][n];
        for (int i = 0; i <n ;i++){
            for (int j = 0; j<n; j++){
                transpuesta[j][i]= matriz[i][j];
            }
        }
        return transpuesta;
    }
    //Calcula la Inversa usando el metodo de cofactores
    public static double[][] inversa(double[][] matriz){
        double det = determinante(matriz);
        if(det==0){
            throw new ArithmeticException("La matriz no tiene inversa (determinante = 0).");
        }
        double[][] cofactores = cofactores(matriz); 
        double[][] adjunta = transponer(cofactores);
        int n =matriz.length;
        double[][] inversa = new double [n][n];
        for(int i = 0; i<n;i++){
            for(int j =0;j<n;j++){
                inversa[i][j]= adjunta[i][j]/det;
            }
        }
        return inversa;
    }
    //Mostrar Matriz
    public static void mostrarMatriz(double[][] matriz){
        for(double [] fila :matriz){
            for(double val: fila){
                System.out.printf("%10.4f",val);
            }
            System.out.println();
        }
    }

}
