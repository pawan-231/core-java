package collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPractise {

    /*


    Stores elements in a continuous memory location
    Allows duplicate values
    Maintains insertion order
    Not synchronized (not thread-safe by default)

    Internally, ArrayList uses an array of type Object[].
    transient Object[] elementData;

    Default initial capacity = 10

    add method operation  :
        Check if there is enough capacity
        If capacity is sufficient → add element
        If not → grow the array (50% percentage increase)
         then  existing element copy at new location (time complexity o(n))

        get(index)  // search based on index (time complexity o(n))
     */



    public static void ArrayListDemo(){

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(56);

        //Method get() set(index, object) add(index,object) remove(index),remove(Object o)
        //index of   lastindexof
        System.out.println(list);

        list.remove(2);//All elements after the deleted index are shifted one position to the left
        //if we remove then
        //   list.set(5,10); //java.lang.IndexOutOfBoundsException: Index 5 out of bounds

     list.set(1,6);
        System.out.println(list);



    }


    /*

            Java’s LinkedList is implemented as a Doubly Linked List.
            Implements: List, Deque, Queue
            Allows duplicates and null values
            Maintains insertion order

            Nodes are not stored in continuous memory
            Each node is created separately
            References (next, prev) connect nodes

            get()  in  O(n)
            delete and add O(1)

            ❌ No random access like ArrayList
     */

    public static void LinkedListDemo(){

        List<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(56);

        //Method addFirst() addLast() removeFirst() removeLast() getFirst() getLast() get(index) remove(object) remove(index)
        System.out.println(list);

        list.remove(2);//All elements after the deleted index are shifted one position to the left
        //if we remove then
        //   list.set(5,10); //java.lang.IndexOutOfBoundsException: Index 5 out of bounds

        list.set(1,6);
        System.out.println(list);



    }



    /*
        ✔ ArrayList → fast read
        ✔ LinkedList → fast insert/delete
        ✔ ArrayList → less memory
        ✔ LinkedList → more memory
        ✔ get() in LinkedList → O(n)
     */

    public static void main(String[] args){
        //ArrayListDemo();
        LinkedListDemo();
    }

}
