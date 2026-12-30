package LinkedList;
import java.util.*;
public class LinkedListpredefinefn {

    public static void main (String[]args){ 

        LinkedList<Integer> ll = new LinkedList<>();
        
        
        ll.addFirst(1);
        ll.addLast(2);
        ll.addFirst(0);
        ll.addFirst(-1);
        System.out.println(ll);
        
        
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
    


}
