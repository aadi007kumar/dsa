import java.util.Scanner;
class Prefix{
    public void array(int[] arr,int size){

        int sumArr[] = new int[size];
        sumArr[0]=arr[0];
        for(int i=1;i<size;i++){
            sumArr[i]=sumArr[i-1]+arr[i];
        }
        
        for(int i = 0;i<size;i++){
            System.out.println(sumArr[i]);
        }
    }
}
public class Demo{
    public static void main(String[] args){
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the size of array: ");
            int size = scan.nextInt();
            scan.nextLine();
            int arr[] = new int[size];
            System.out.println("Enter " + size + " elements:");
            
            for(int i=0;i<size;i++){
                arr[i] = scan.nextInt();
            }
            Prefix obj = new Prefix();
            obj.array(arr, size);
        }

        

        
        


    }
}