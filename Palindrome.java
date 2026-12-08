public class Palindrome {
     static Boolean isPalindrome(String Str, int start, int end){

        if (start >= end) {
            return true;
}
        if(Str.charAt(start) != Str.charAt(end)) {
            return false;
        } 
        return isPalindrome(Str, start + 1, end - 1);
     }
     public static void main(String[] args) {
        String Str = "madam";
        if (isPalindrome(Str, 0, Str.length() - 1)) {
            System.out.println("It is a Palindrome" );
        } else {
            System.out.println("It is not a Palindrome");
        }
     }
}