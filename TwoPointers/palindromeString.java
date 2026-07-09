package TwoPointers;
public class palindromeString {
    public static void main(String[] args){
        String name = "malayalam";
        int L = 0;
        int R = name.length() -1;
        boolean isPalindrome=true;
        while(L<R){
            if(name.charAt(L)!=name.charAt(R)){
                isPalindrome = false;
                break;
            }
            L++;
            R--;
        }
        if(isPalindrome){
            System.out.println("String is palindrome");
        }else{
            System.out.println("String is not palindrome");
            
        }
    }
}
                
            
            
        
