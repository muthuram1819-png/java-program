package recursion;

public class print {

    static void display(int n) {

        if(n == 5) {
            return;
        }

        System.out.println(n);

        display(n +1);
    }

    public static void main(String[] args) {

        display(1);

    }
}