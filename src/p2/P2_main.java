package p2;

public class P2_main {
    public static void main(String[] args) {
        int[] temp = {1,2,3,4,5,6,7,8,9};
        System.out.println(pairwiseDifferent(temp));
    }

    public static boolean pairwiseDifferent(int[] someNumbers) {
        for (int i = 0; i < someNumbers.length; i++) {
            for (int j = i + 1; j < someNumbers.length; j++) {
                if(someNumbers[i] == someNumbers[j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
