package array;
import java.util.*;

public class duplicate {
    public static void main(String[] args) {

        int[] a ={10, 20, 10, 30, 20, 40};

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < a.length; i++) {

            if(!set.add(a[i])) {
                System.out.print(a[i] + " ");
            }
        }
    }
}