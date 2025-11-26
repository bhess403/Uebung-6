package h3;

import java.lang.reflect.Array;
import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[] a = {3,1,2};
        int[] b = {1,3,2};

        System.out.println(compareArraysVal(a, b));
    }


    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a == null || b == null) {
            return false;
        }
        if (a.length != b.length) {
            return false;
        }

        int[] aCopy = Arrays.copyOf(a, a.length);
        int[] bCopy = Arrays.copyOf(b, b.length);

        Arrays.sort(aCopy);
        Arrays.sort(bCopy);

        for (int i = 0; i < a.length; i++) {
            if (aCopy[i] != bCopy[i]) {
                return false;
            }
        }

        return true;
    }
}
