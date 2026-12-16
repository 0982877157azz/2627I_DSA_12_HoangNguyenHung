o  import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Collections;
import java.util.PriorityQueue;

public class runningMedian {
    public static double[] runningMedian(int[] a) {
        PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> upper = new PriorityQueue<>();
        double[] medians = new double[a.length];

        for (int i = 0; i < a.length; i++) {
            if (lower.isEmpty() || a[i] <= lower.peek()) {
                lower.add(a[i]);
            } else {
                upper.add(a[i]);
            }

            // Keep lower the same size as upper, or one element larger.
            if (lower.size() > upper.size() + 1) {
                upper.add(lower.poll());
            } else if (upper.size() > lower.size()) {
                lower.add(upper.poll());
            }

            if (lower.size() == upper.size()) {
                medians[i] = ((double) lower.peek() + upper.peek()) / 2.0;
            } else {
                medians[i] = lower.peek();
            }
        }
        return medians;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer input = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in)));
        input.nextToken();
        int n = (int) input.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            input.nextToken();
            a[i] = (int) input.nval;
        }

        StringBuilder output = new StringBuilder();
        for (double median : runningMedian(a)) {
            // Integer inputs give medians ending in .0 or .5.
            output.append(median).append('\n');
        }
        System.out.print(output);
    }
}
