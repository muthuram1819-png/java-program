package string;
import java.util.Scanner;

public class removeduplicate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        StringBuilder sb=new StringBuilder(s);
        System.out.println("The String is:" + sb);
        System.out.println("After removing duplicates:");
        for(int i=0;i<sb.length();i++){
            
            for(int j=i+1;j<sb.length();j++){
                if(sb.charAt(i)==sb.charAt(j)){
                    sb.deleteCharAt(j);
                    j--;
                }
             }
            
        }
        System.out.println(sb);
        
        sc.close();
    }
 
    
}
