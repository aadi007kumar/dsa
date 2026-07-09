import java.util.Arrays;
public class reverseArray {
    public static void main(String[] args) {
        int arr[] = {1,2,4,3,9};
        int L = 0;
        int R=arr.length-1;
        while (L<R){
            int temp = arr[L];
            arr[L]=arr[R];
            arr[R]=temp;
            L++;
            R--;
        }
        System.out.println(Arrays.toString(arr));
    }
}