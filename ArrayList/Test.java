package ArrayList;
import java.util.Collections;
import java.util.ArrayList;
class Main {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        System.out.println(a);

        a.add(0, 5);
        a.add(1, 15);
        a.add(2, 25);
        a.add(3, 35);
        System.out.println(a);


        a.set(0, 1);
        a.set(1, 10);
        a.set(2,100);
        a.set(3, 1000);
        System.out.println(a);


        a.remove(0);
        a.remove(1);// again remove a element from the index of new list aobtion from privous remove operatin
        a.remove(2);
        a.remove(3);
        System.out.println(a);


        int element = a.get(3);
        System.out.println(element);

        // Sorting 
        Collections.sort(a); //ascending
        System.out.println(a);

        Collections.sort(a,Collections.reverseOrder());
        System.out.println(a);
    }
}