package leet;

import java.util.Stack;

public class isValid20 {
    public boolean isValid(String s) {
        Stack<Character> fir=new Stack<>();

        for(char c:s.toCharArray()){
            if(c=='(' || c=='{' || c=='['){
                fir.push(c);
            }
            else{
                if(fir.isEmpty()){
                    return false;
                }
                char top=fir.pop();
                if((c==')' && top!='(') ||
                        (c=='}' && top!='{') ||
                        (c==']' && top!='[')){
                    return false;
                }


            }

        }
        return fir.isEmpty();

    }

    public static void main(String[] args) {
        
    }
}
