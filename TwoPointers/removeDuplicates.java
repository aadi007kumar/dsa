package TwoPointers;

import java.util.Arrays;

public class removeDuplicates {
    public static void main(String[] args) {
        int arr[] = { 1, 1, 2, 3, 4, 4, 5, 6, 6 };
        int L = 0;
        for (int R = 1; R < arr.length; R++) {
            if (arr[L] != arr[R]) {
                L++;
                arr[L] = arr[R];
            }
        }
        System.out.println(L + 1);
        System.out.println(Arrays.toString(arr));
    }
}
