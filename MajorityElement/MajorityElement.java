package MajorityElement;

public class MajorityElement {
    
    public int findMajorityElement(int[] arr) {
        return findMajorityHelper(arr, 0, arr.length - 1);
    }
    
    private int findMajorityHelper(int[] arr, int left, int right) {
        // Caso base
        if (left == right) {
            return arr[left];
        }
        
        // Divide
        int mid = left + (right - left) / 2;
        int leftMajority = findMajorityHelper(arr, left, mid);
        int rightMajority = findMajorityHelper(arr, mid + 1, right);
        
        // Si ambas mitades tienen el mismo mayoritario
        if (leftMajority == rightMajority) {
            return leftMajority;
        }
        
        // Conquista: contar ocurrencias de cada candidato
        int leftCount = countInRange(arr, leftMajority, left, right);
        int rightCount = countInRange(arr, rightMajority, left, right);
        
        // Verificar si alguno es mayoritario en el rango completo
        int rangeSize = right - left + 1;
        if (leftCount > rangeSize / 2) {
            return leftMajority;
        }
        if (rightCount > rangeSize / 2) {
            return rightMajority;
        }
        
        return -1;
    }
    
    private int countInRange(int[] arr, int num, int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            if (arr[i] == num) {
                count++;
            }
        }
        return count;
    }
}
