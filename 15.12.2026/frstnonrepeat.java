package string;
import java.util.Scanner;

public class frstnonrepeat {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        String word="";
        
        System.out.println("The String is:" + s);
        for(int i=0;i<s.length();i++){
            int count=1;
            for(int j=0;j<s.length();j++){
                if(i!=j && s.charAt(i)==s.charAt(j)){
                    count++;
                
                }

                }
                if(count==1){
                    word=word+s.charAt(i);
                    break;
                }
            }
        
        System.out.println("The first non-repeating character is:" + word);
        sc.close();
    }
 
    
}
