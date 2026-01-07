package collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class stackPractise {

    /*
        Stack is a class, not an interface
        It extends Vector
        Thread-safe (because Vector is synchronized)
        Considered legacy → not recommended for new code
     */
    public static  void legacyStack(){

        Stack<Integer> stack = new Stack<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        // Peek
        System.out.println("Top element: " + stack.peek());

        // Pop
        System.out.println("Popped: " + stack.pop());

        System.out.println("After pop: " + stack);

        // Search
        System.out.println("Position of 10: " + stack.search(10));

        // Empty check
        System.out.println("Is stack empty? " + stack.empty());
    }


    /*
        ArrayDeque is a resizable-array implementation of Deque
        No capacity restriction (grows dynamically)
        Not thread-safe
        Faster than Stack and LinkedList
        it is Circular array
        Null elements are not allowed in ArrayDeque
     */
    public static void modernStack(){
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.pop());  // 30
        System.out.println(stack.peek()); // 20
    }

    public static void main(String arg[]){


    }
}
