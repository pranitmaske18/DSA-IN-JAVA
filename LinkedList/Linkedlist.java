package LinkedList;
//import java.util.*;
public class Linkedlist {
    public static class Node{
        int data;
        Node next;

        public Node(int data){          // Constructor
            this.data=data;
            this.next=null;
        }
    }


    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){
        //Step 1 
        Node newNode= new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return ;
        }

        // step2
        newNode.next=head;

        //step3
        head=newNode;
    }

    public void addLast(int data){
        Node newNode= new Node(data);
        size++;
            if(head==null){
                head=tail=newNode;
                return ;
            } 
            tail.next=newNode;
            tail=newNode;  
    }

    // Add in Middle of LL
    public void add(int idx, int data){
        // if indx is 0 or want to add first
        if(idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp=head;
        int i =0;

        while (i<idx-1) {
            temp=temp.next;
            i++;    
        }

        newNode.next=temp.next;
        temp.next=newNode;
    }


    // To remove Node from link list
    public int removeFirst(){
        if(size==0){
            System.out.println("LL is emty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val = head.data;
            head= tail=null;
            size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }


    
    public void print(){
        if ( head==null){
            System.out.println("LinkedList is empty");
            return ;
        }
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+"->> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Linkedlist ll= new Linkedlist();
        ll.print();
        ll.addFirst(1);
        ll.print();
        ll.addFirst(2);
        ll.print();
        ll.addLast(4);
        ll.print();
        ll.addLast(5);
        ll.print();
        ll.add(2,9);
        ll.print();
        System.out.println(size);
    }
}
