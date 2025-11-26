package h3;

public class H3_main {
    public static void main(String[] args) {
        int[] a = {3,1,2};
        int[] b = {1,3,2};

        System.out.println(compareArraysVal(a, b));
    }


    static void bubblesort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        bubblesort(a);
        bubblesort(b);

        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
