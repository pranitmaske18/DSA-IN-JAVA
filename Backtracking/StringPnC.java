package Backtracking;

public class StringPnC {
    public static void findPnc(String str, String ans){
        //int count =0;
        //base case
        if(str.length()== 0){
            System.out.print(ans + " ");
            //System.out.print(ans.length());
            return;
        }
        // recusion
        
        for(int i =0 ; i<str.length();i++){
            char curr =str.charAt(i);
            String newstr= str.substring(0,i)+str.substring(i+1);
            findPnc(newstr, ans+curr);
            
            
        }
        
    }
// TIME COMPLECITY (n * N! )
    public static void main(String args[]){
        String str ="ABC";
        findPnc(str,"");
    }
}
