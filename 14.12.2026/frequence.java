package array;
import java.util.Scanner;
public class frequence {
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Size of Array:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter the values of Array:");
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }   
    
    for(int i=0;i<n-1;i++){
        boolean l=true;
        for(int k=0;k<i;k++){
            if(a[i]==a[k]){
                l=false;
                break;
            }
        }
          int count=1;
          if(l==true){
        for(int j=i+1;j<n;j++){
            if(a[i]==a[j]){
                count++;
                
            }
        }
    }
    if(l==true){
        System.out.println(a[i]+" Occurs in:"+count+"times");
    }

    }
     sc.close();
    }
    
}
