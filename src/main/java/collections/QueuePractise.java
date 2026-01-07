package collections;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;


/*

        Method	        Purpose
        offer(e)	    Add element (preferred)
        poll()	        Remove & return head
        peek()	        View head without removing
        add(e)	        Add (throws exception if fails)
        remove()	    Remove (throws exception if empty)
 */


public class QueuePractise {

    /*
        Elements ordered by:
            Natural ordering Or Comparator
            Internal structure: Binary Heap
        Not FIFO
     */
    public static void PriorityQueue(){
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(1);//return false if not added
        pq.add(2);// return exception

    }

    /*
        Implements Queue & Deque
        Internal structure: Doubly linked list
        Maintains FIFO order

        Blocking Queue : LinkedBlockingQueue
     */
    public  static void LinkedListQueue(){
        Queue<Integer> queue = new LinkedList<>();


        // 1. Enqueue (add elements)
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Queue: " + queue);

        // 2. Dequeue (remove elements)
        System.out.println("Removed: " + queue.poll()); // 10
        System.out.println("Removed: " + queue.poll()); // 20

        System.out.println("Queue after removal: " + queue);

        // 3. Peek (view front element)
        System.out.println("Front element: " + queue.peek());

        // 4. Check size
        System.out.println("Size: " + queue.size());

        // 5. Check if empty
        System.out.println("Is queue empty? " + queue.isEmpty());

    }

    /*
        Implements Deque
        Internal structure: Circular resizable array
        Faster than LinkedList
        No null allowed

        Blocking queue : ArrayBlockingQueue
     */
    public static void ArrayDeque(){
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println(queue.poll()); // 10
        System.out.println(queue.peek()); // 20
        System.out.println(queue);
    }


}
