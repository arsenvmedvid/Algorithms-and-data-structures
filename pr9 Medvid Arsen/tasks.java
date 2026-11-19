import java.util.Arrays;
import java.util.Random;

public class Pr9 {

    static int[] generateArray(int size) {
        Random r = new Random();
        int[] a = new int[size];
        for (int i = 0; i < size; i++) a[i] = r.nextInt(20_001) - 10_000;
        return a;
    }

    static int bySort(int[] original) {
        int[] a = original.clone();
        Arrays.sort(a);
        return a[a.length - 6];
    }

    static int byTopArray(int[] a) {
        int[] top = new int[6];
        Arrays.fill(top, Integer.MIN_VALUE);
        for (int x : a) {
            if (x <= top[5]) continue;
            int i = 5;
            while (i > 0 && top[i - 1] < x) {
                top[i] = top[i - 1];
                i--;
            }
            top[i] = x;
        }
        return top[5];
    }

    static int byMax(int[] original) {
        int[] a = original.clone();
        int max = 0;
        for (int k = 0; k < 6; k++) {
            int index = 0;
            for (int i = 1; i < a.length; i++)
                if (a[i] > a[index]) index = i;
            max = a[index];
            a[index] = Integer.MIN_VALUE;
        }
        return max;
    }

    static long measure(int method, int[] a) {
        long start = System.currentTimeMillis();
        int result = 0;
        if (method == 1) result = bySort(a);
        if (method == 2) result = byTopArray(a);
        if (method == 3) result = byMax(a);
        long time = System.currentTimeMillis() - start;
        System.out.print("[" + result + "] ");
        return time;
    }

    public static void main(String[] args) {
        int[] sizes = {10_000, 100_000, 1_000_000, 10_000_000, 100_000_000};
        for (int size : sizes) {
            long[][] times = new long[3][3];
            for (int run = 0; run < 3; run++) {
                int[] a = generateArray(size);
                for (int m = 0; m < 3; m++) times[m][run] = measure(m + 1, a);
            }
            System.out.println();
            System.out.print(size + ": ");
            for (int m = 0; m < 3; m++) {
                long avg = (times[m][0] + times[m][1] + times[m][2]) / 3;
                System.out.print("Спосіб " + (m + 1) + " = " + avg + "(" + times[m][0] + " " + times[m][1] + " " + times[m][2] + ")   ");
            }
            System.out.println();
        }
    }
}