package stack;
import java.util.*;

public class baracket {
    
    public boolean function(String str){
       Deque<Character> nc= new ArrayDeque<>();
      for(char c:str.toCharArray()){
        if(c=='(' || c=='{' || c=='['){
            nc.push(c);
        }else{
            if(nc.isEmpty()){
                return false;

            }
            
            if (c==')' && nc.peek() !='('){
                return false;
            }
                    else if(c=='}' && nc.peek() !='{'){
                return false;
            }
            else if(c==']' && nc.peek()!='['){
                return false;
            } 

        }
        nc.pop();

    }
      
      return nc.isEmpty() ;
    }
}

