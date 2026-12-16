package string;
import java.util.Scanner;

public class duplicate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        System.out.println("The String is:" + s);
         System.out.println("Duplicate characters is:");
        for(int i=0;i<s.length();i++){
            boolean c=true;
            for(int k=0;k<i;k++){
                if(s.charAt(i)==s.charAt(k)){
                    c=false;
                    break;
                }
            }
            int a=s.charAt(i);
            int count=1;
            if(c==true){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                }

            }
        }
            if(c==true && count>1){
            System.out.print(s.charAt(i)+" ");
            }
        }
        
        sc.close();
    }
 
    
}
