package SmallerElementsCount;

public class SmallerElementsCount {
    
    private class Element {
        int value;
        int index;
        
        Element(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }
    
    public int[] countSmaller(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Element[] elements = new Element[n];
        
        for (int i = 0; i < n; i++) {
            elements[i] = new Element(arr[i], i);
        }
        
        mergeSort(elements, 0, n - 1, result);
        return result;
    }
    
    private void mergeSort(Element[] arr, int left, int right, int[] result) {
        if (left >= right) {
            return;
        }
        
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid, result);
        mergeSort(arr, mid + 1, right, result);
        merge(arr, left, mid, right, result);
    }
    
    private void merge(Element[] arr, int left, int mid, int right, int[] result) {
        Element[] temp = new Element[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;
        int rightCount = 0;
        
        while (i <= mid && j <= right) {
            if (arr[j].value < arr[i].value) {
                rightCount++;
                temp[k++] = arr[j++];
            } else {
                result[arr[i].index] += rightCount;
                temp[k++] = arr[i++];
            }
        }
        
        while (i <= mid) {
            result[arr[i].index] += rightCount;
            temp[k++] = arr[i++];
        }
        
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        
        System.arraycopy(temp, 0, arr, left, temp.length);
    }
}
