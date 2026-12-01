import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class PracticeinClass {
    public static void main (String[] args) {
        Scanner in = new Scanner (System.in);
        ArrayList<Integer> list = new ArrayList<>(); // integer
        // list.add(0, 65); // индекс 0
        //list.add(23);    // индекс 1
        //list.add(7);     // индекс 2
       // list.add(42);    // индекс 3
        //list.add(10);    // индекс 4 (теперь этот индекс существует)

        //list.set(4, 70); // заменит 10 на 70


       // System.out.println(list.size());
        //int n = in.nextInt();
        //for(int i = 0; i < n; i++) {
          //  int val = in.nextInt();
           // list.add(val);
       // }
        //for(int item:list) {
           // System.out.print(item + " ");
       // }
        System.out.println(list.indexOf(Integer.valueOf(45)));
        list.clear();
        System.out.println();
        if (list.isEmpty());
        System.out.println("YES");

        list.add(23);
        list.add(65);
        list.add(5);
        list.add(45);
        list.add(70);
        list.add(45);

        Collections.reverse(list);
        Collections.shuffle(list);
        System.out.println(list);

        int mn = Collections.min(list);
        int mx = Collections.max(list);
        System.out.println(mn + " " + mx);

        ArrayList<Integer> zeros = new ArrayList<>(Collections.nCopies(5, 0));
        System.out.println(zeros);

        ArrayList<String> sca25c = new ArrayList<>();
        sca25c.add("Sirena");
        sca25c.add("Asman");
        sca25c.add("Uguzbek");
        System.out.println(sca25c);





    }
}
