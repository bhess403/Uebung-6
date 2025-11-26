package p3;

public class P3_main {
    public static void main (String[] args) {
    int[] input = {1,-4,-6,-5,-2};
    System.out.println(methode(input));
    }

    public static int methode(int[] a) {
        int max = Math.abs(0);
        int zweitmax = Math.abs(0);
        int k = a.length - 1;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (Math.abs(a[j]) > Math.abs(a[i])) {
                    max = a[j];
                    zweitmax = a[i];
                }
            }
        }
        return zweitmax;
    }
}

