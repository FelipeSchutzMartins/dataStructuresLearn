import java.util.Random;

public class QuickSort {

    public static void main(String... args) {
        int[] arr = new int[10];
        Random random  = new Random();

        for (int i=0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        quickSort(arr, 0, arr.length - 1);

        for (int i=0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    
    public static void quickSort(int[] array, int start, int end) {
        if (end <= start) return;

        int pivot = array[end];
        int i = start - 1;

        for (int j = start; j <= end - 1; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        
        i++;
        int temp = array[i];
        array[i] = array[end];
        array[end] = temp;
        
        quickSort(array, start, i - 1);
        quickSort(array, i + 1, end);
    }
}