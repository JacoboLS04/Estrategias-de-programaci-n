package MajorityElement;

public class Main {
    public static void main(String[] args) {
        MajorityElement me = new MajorityElement();
        
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        int result = me.findMajorityElement(arr);
        
        System.out.println("Arreglo: [2, 2, 1, 1, 1, 2, 2]");
        System.out.println("Majority Element: " + result);
        System.out.println("Esperado: 2");
        
        // Caso sin elemento mayoritario
        int[] arr2 = {1, 2, 3, 4, 5};
        int result2 = me.findMajorityElement(arr2);
        System.out.println("\nArreglo: [1, 2, 3, 4, 5]");
        System.out.println("Majority Element: " + result2);
        System.out.println("Esperado: -1");
    }
}
