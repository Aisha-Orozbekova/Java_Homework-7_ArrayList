import java.util.Scanner;
import java.util.ArrayList;
public class Task6 {
    public static void main (String[]args) {
        Scanner in = new Scanner (System.in);

        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();

        for(int i = 0; i < n; i ++) {
            numbers.add(in.nextInt());
        }
        for (int i = n -1; i >= 0; i--){
            System.out.print(numbers.get(i));
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}
