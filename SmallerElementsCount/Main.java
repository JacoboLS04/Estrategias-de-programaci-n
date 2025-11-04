package SmallerElementsCount;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        SmallerElementsCount sec = new SmallerElementsCount();
        
        int[] arr = {5, 2, 6, 1, 3};
        int[] result = sec.countSmaller(arr);
        
        System.out.println("Arreglo: [5, 2, 6, 1, 3]");
        System.out.println("Resultado: " + Arrays.toString(result));
        System.out.println("Esperado: [3, 1, 2, 0, 0]");
    }
}
