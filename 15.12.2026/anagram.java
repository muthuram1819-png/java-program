package string;
import java.util.Scanner;

public class anagram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String 1:");
        String s1=sc.nextLine();
        StringBuilder sb1=new StringBuilder(s1);
        System.out.println("Enter the String 2:");
        String s2=sc.nextLine();
        StringBuilder sb2=new StringBuilder(s2);
        System.out.println("The String is:" + s1);
        System.out.println("The String is:" + s2);
        if(sb1.length()==sb2.length()){

        for(int i=0;i<sb1.length();i++){
            for(int j=0;j<sb2.length();j++){
                if(sb1.charAt(i)==sb2.charAt(j)){
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i--;
                    j--;
                    break;
                }

            }
        }
    }
    

    if(sb1.length()==0 && sb2.length()==0){
        System.out.println("Strings Are Anagram");
    }
    else{
        System.out.println("Strings Are Not Anagram");
    }
        
        sc.close();
    }
 
    
}
