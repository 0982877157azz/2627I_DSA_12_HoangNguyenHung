import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class missingNumbers {
    public static int[] missingNumbers(int[] arr, int[] brr) {
        // Values in the original list are between 1 and 10000.
        int[] frequency = new int[10001];
        for (int value : brr) {
            frequency[value]++;
        }
        for (int value : arr) {
            frequency[value]--;
        }

        int[] missing = new int[frequency.length];
        int count = 0;
        for (int value = 1; value < frequency.length; value++) {
            if (frequency[value] > 0) {
                // Add each missing value once, even if several copies are missing.
                missing[count++] = value;
            }
        }
        return Arrays.copyOf(missing, count);
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer input = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in)));
        input.nextToken();
        int n = (int) input.nval;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            input.nextToken();
            arr[i] = (int) input.nval;
        }

        input.nextToken();
        int m = (int) input.nval;
        int[] brr = new int[m];
        for (int i = 0; i < m; i++) {
            input.nextToken();
            brr[i] = (int) input.nval;
        }

        int[] missing = missingNumbers(arr, brr);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < missing.length; i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(missing[i]);
        }
        System.out.println(output);
    }
}
