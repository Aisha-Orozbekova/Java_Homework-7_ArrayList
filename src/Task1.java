import java.util.Scanner;
import java.util.ArrayList;
public class Task1 {
    public static void main (String[]args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            list.add(in.nextInt());
        }
        for(int i = 0; i < list.size(); i++) {
            if (list.get(i) < 0) {
                list.set(i,0);
            }
        }
        for(int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if(i < list.size() - 1) {
                System.out.print(" ");
            }
        }

    }
}
