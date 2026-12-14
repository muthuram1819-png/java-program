package array;
import java.util.Scanner;
public class removeduplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++){
        
             arr[i]= sc.nextInt();
        }
        System.out.println("The array is:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    for(int k=j;k<n-1;k++){
                        arr[k]=arr[k+1];
                    }
                    n--;
                    j--;
                }
            }
        }
        System.out.println("The array after removing duplicates is:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        sc.close();
            
    }
}


/*package array;
import java.util.Arrays;

public class removeduplicate{
    public static void main(String[] args) {

        int[] a = {10, 20, 10, 30, 20, 40};

        int[] result = Arrays.stream(a).distinct().toArray();

        System.out.println(Arrays.toString(result));
    }
}*/