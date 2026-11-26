import java.util.Random;

public class InsertionSort {
    
    public static void main(String... args) {
        int[] arr = new int[10];
        Random random = new Random();

        for (int i=0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        insertionSort(arr);

        for (int i=0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }


    private static void insertionSort(int[] arr) {
        for (int i=1; i < arr.length; i++) {
            int currentValue = arr[i];
            
            int j = i - 1;
            while (j >= 0 && arr[j] > currentValue) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j+1] = currentValue;
        }
    }
}
