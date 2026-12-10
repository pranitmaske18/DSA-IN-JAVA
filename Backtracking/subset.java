package Backtracking;

public class subset {
    public static void findsubset(String str ,String ans,int i){
        //base case 
        if(i== str.length()){
            System.out.print(ans+" ");
            return;
        }
        // yes case
        findsubset(str, ans+str.charAt(i), i+1);
        // no choice
        findsubset(str, ans, i+1);
    }

    public static void main(String[] args) {
        String str = "ABC";
        findsubset(str, "", 0);
    }

}
