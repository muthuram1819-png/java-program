package string;
import java.util.Scanner;

public class reverse {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        String reverse="";
        System.out.println("The String is:" + s);
        System.out.println("The Reverse String is:");
        for(int i=s.length()-1;i>=0;i--){
            reverse=reverse+s.charAt(i);
        }
           System.out.println(reverse);
        sc.close();
    }
 
    
}
