package Stack;
import java.util.ArrayList;
public class StackC {
    ArrayList<Integer> list = new ArrayList<>();

    public boolean isEmpty(){
        return list.size() == 0;
        }
    
        //push
    public void push(int data){
        list.add(data);
        }

        //pop
    public int pop(){
        int top = list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;

        }

        //peek
    public int peek(){
        return list.get(list.size()-1);
        }
    

    public static void main (String[] args){
            StackC s = new StackC();
            s.push(1);
            s.push(2);
            s.push(3);
                
            while(!s.isEmpty()){
                System.out.println(s.peek());
                s.pop();
            }
        }
    }
    
    

