package new_project;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;

public class Stack {
    
   public boolean isValid(String s){

    Deque<Character> stack = new ArrayDeque<>();

    for (char c : s.toCharArray()){

        if (c == '(' || c == '{' || c == '['){
            stack.push(c);
        }else{
            if(stack.isEmpty()) return false;
            char cooked = stack.pop();

            if(!matcher(cooked,c)) return false;
        }
    }
    return stack.isEmpty();
   }

   public boolean matcher( char input, char output){
      return (input == '(' && output == ')') || (input == '[' && output == ']') || (input == '{' && output == '}');
   }

    class MinStack {
        
        private Deque<Integer> mainStack;
        private Deque<Integer> minStack;

        public MinStack(){
            mainStack = new ArrayDeque<>();
            minStack = new ArrayDeque<>();
        }

        public void push(int val){

            mainStack.push(val);

            if (minStack.isEmpty()) {
    minStack.push(val);
} else {
    minStack.push(Math.min(val, minStack.peek()));
}
        }

        public void pop(){

            mainStack.pop();

            minStack.pop();

        }

        public int top(){

            return mainStack.peek();
        }

        public int getMin(){
            return minStack.peek();
        }
    }
}


