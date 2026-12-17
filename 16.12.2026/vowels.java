package string;
import java.util.Scanner;

public class vowels {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        System.out.println("The String is:" + s);
         
        int total=s.length();
        int count=0;
        for(int i=0;i<s.length();i++){
            switch(s.charAt(i)){

                case 'a':
                case 'A':
                    count++;
                    break;

                case 'e':
                case 'E':
                    count++;
                    break;  
                    
                case 'i':
                case 'I':
                    count++;
                    break;

                case 'o':
                case 'O':
                    count++;
                    break; 

                case 'u':
                case 'U':
                    count++;
                    break; 

                default:
                     break;
            }

            }
            System.out.println("Vowels:"+count);
            total=total-count;
            System.out.println("Consonants:" + total);
        
           
        sc.close();
    }
}
    
 
    

