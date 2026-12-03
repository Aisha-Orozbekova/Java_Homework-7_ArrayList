import java.util.Scanner;
import java.util.ArrayList;
public class Task3 {
    public static void main (String[]args) {
        Scanner in = new Scanner (System.in);
        int n = in.nextInt();
        int m = in.nextInt();

       ArrayList<Integer> firstList = new ArrayList<>();
       for (int i = 0; i < n; i++) {
           firstList.add(in.nextInt());
       }

       ArrayList<Integer> secondList = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            secondList.add(in.nextInt());
        }

        firstList.addAll(secondList);

        for (int i = 0; i < firstList.size(); i++) {
            System.out.print(firstList.get(i));
            if (i < firstList.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
