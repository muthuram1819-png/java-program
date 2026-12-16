package string;
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        String reverse="";
        System.out.println("The String is:" + s);
        
        for(int i=s.length()-1;i>=0;i--){
            reverse=reverse+s.charAt(i);
        }
        System.out.println("The Reverse String is:"+reverse);
        if(s.equals(reverse)){
            System.out.println("String is Palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }
           
        sc.close();
    }
 
    
}
