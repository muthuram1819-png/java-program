package string;
import java.util.Scanner;

public class countword {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        System.out.println("The String is:" + s);
        String[] v=s.trim().split("\\s+");
        System.out.println("Total words:"+v.length);
       
       
        sc.close();
    }
 
    
}

/*package string;
import java.util.Scanner;

public class countword {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        System.out.println("The String is:" + s);
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' ' &&(i==0 || s.charAt(i-1)==' ')){
                count++;
            }
        }
        System.out.println("Total words:"+count);
        
        sc.close();
    }
 
    
}*/

