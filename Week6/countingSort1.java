import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

public class countingSort1 {
    public static int[] countingSort(int[] arr) {
        int[] frequency = new int[100];
        for (int value : arr) {
            frequency[value]++;
        }
        return frequency;
    }

    public static void main(String[] args) throws IOException {
        // Read large inputs regardless of spaces or line breaks.
        StreamTokenizer input = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in)));
        input.nextToken();
        int n = (int) input.nval;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            input.nextToken();
            arr[i] = (int) input.nval;
        }

        int[] frequency = countingSort(arr);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < frequency.length; i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(frequency[i]);
        }
        System.out.println(output);
    }
}
