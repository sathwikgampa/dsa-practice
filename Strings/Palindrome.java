package Strings;

public class Palindrome {
    public static boolean checkPalindrome(String str){
        for(int i=0;i<str.length()/2;i++){
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-i-1)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "racecar";
        String str2 = "sathwik";
        System.out.println(checkPalindrome(str1));
        System.out.println(checkPalindrome(str2));
    }
}
