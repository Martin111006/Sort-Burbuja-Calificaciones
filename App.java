import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        InsertionSort s1 = new InsertionSort();
        BubbleSort s2 = new BubbleSort();
        Scanner sc = new Scanner(System.in);
        Boolean bandera = true;
            
        
        System.out.println("Ingresa el número de calificaciones: ");
        int n = sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Ingresa la calificación "+i+" : ");
            int j = sc.nextInt();
            arr[i] = j;  
        }
        System.out.println("Desordenado: "+Arrays.toString(arr));
        s2.sort(arr);
        System.out.println("Arreglado: "+Arrays.toString(arr));
        }
    }
