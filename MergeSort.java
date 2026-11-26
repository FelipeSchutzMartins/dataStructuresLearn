import java.util.Random;
import java.util.*;

public class MergeSort {
    
    public static void main(String... args) {
        int[] arr = new int[10];
        Random random  = new Random();

        for (int i=0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        int[] sortedArray = mergeSort(arr);

        for (int i=0; i < sortedArray.length; i++) {
            System.out.println(sortedArray[i]);
        }
    }


    private static int[] mergeSort(int[] arr) {
        int length = arr.length;
    

        if (arr.length <= 1) {
            return arr;
        }
        
        int middle = length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, middle);
        int[] right = Arrays.copyOfRange(arr, middle, length);

        return merge(mergeSort(left), mergeSort(right));
    }

    private static int[] merge(int[] leftArray, int[] rightArray) {
        int [] result = new int[leftArray.length + rightArray.length];

        int leftIndex = 0;
        int rightIndex = 0;
        int resultIndex = 0;
        while (leftIndex < leftArray.length && rightIndex < rightArray.length){
            if (leftArray[leftIndex] < rightArray[rightIndex]) {
                result[resultIndex++] = leftArray[leftIndex++];
            } else {
                result[resultIndex++] = rightArray[rightIndex++];
            }
        }

        while (leftIndex < leftArray.length) {
            result[resultIndex++] = leftArray[leftIndex++];
        }

        while (rightIndex < rightArray.length) {
            result[resultIndex++] = rightArray[rightIndex++];
        }

        return result;
    }
}
