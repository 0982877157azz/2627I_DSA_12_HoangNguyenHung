import java.util.Scanner;

public class runningTimeAndCorrectness {
    public static void insertionSort(int[] arr) {
        // Before each iteration, arr[0..i-1] is sorted.
        for (int i = 1; i < arr.length; i++) {
            int temp = arr[i];
            int j = i - 1;

            // Include index 0 and check the index before accessing arr[j].
            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
            // Inserting temp keeps arr[0..i] sorted.
        }
        // When the loop ends, the entire array is sorted.
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        insertionSort(arr);

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(arr[i]);
        }
        System.out.println(output);
    }
}
