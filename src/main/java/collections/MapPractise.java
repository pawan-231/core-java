package collections;

import java.util.*;

/*
    A map is a part of the collection framework but it does not implement a collection interface.
    A map stores values based on Key and value Pair.
    Duplicate value of the key is not allowed. In short, Key must be unique while duplicates values are allowed.
 */
public class MapPractise {


    /*
        HashMap internally uses:
            Array of buckets    Node<K,V>[] table;  size of bucket array (default 16)
            Each bucket contains Node objects
            Collision handled using LinkedList / Tree


            load factor is 0.75


            Resizing (Rehashing)
            When:
                  size > capacity × load_factor
              Then:
                    Array size is doubled
              All entries are rehashed
            New indices are recalculated

            This operation is expensive (O(n)), but happens infrequently.
     */
    public static void hashMapDemo(){
        Map<Integer,String> map = new HashMap<>();
        commonCode(map);
    }


    /*
        extend hashmap and equence map
        hash table to store data
        Maintains insertion order
        Uses doubly linked list to maintain order
        Slightly slower than HashMap
     */
    public static void linkedHashMapDemo(){
        Map<Integer,String> map = new LinkedHashMap<>();
        commonCode(map);
    }


    /*
        TreeMap is a Map implementation in Java that stores key-value pairs in a sorted order.
        Sorting can be:
            Natural order (keys implement Comparable)
            Custom order (using a Comparator)
        Internal structure: Red-Black Tree (self-balancing binary search tree)
        Key operations (get, put, remove) → O(log n) because of tree traversal
     */

    public static void TreeMapDemo(){
        Map<Integer,String> map = new TreeMap<>();
        commonCode(map);
    }

    public static void  main(String[] args){
        TreeMapDemo();
    }


    public static  void commonCode(Map<Integer, String> map ){


        // 2. Put (Insert)
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");

        // Duplicate key (value will be replaced)
        map.put(2, "Orange");

        // 3. Get value
        System.out.println("Get key 2: " + map.get(2)); // Orange

        // 4. Contains Key
        System.out.println("Contains key 3: " + map.containsKey(3));

        // 5. Contains Value
        System.out.println("Contains value Apple: " + map.containsValue("Apple"));

        // 6. Remove
        map.remove(1);
        System.out.println("After removal: " + map);

        // 7. Size
        System.out.println("Size: " + map.size());

        // 8. isEmpty
        System.out.println("Is Empty: " + map.isEmpty());

        // 9. Iterate using Entry Set
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 10. Iterate Keys
        Set<Integer> keys = map.keySet();
        System.out.println("Keys: " + keys);

        // 11. Iterate Values
        Collection<String> values = map.values();
        System.out.println("Values: " + values);

        // 12. getOrDefault
        System.out.println(map.getOrDefault(5, "Not Found"));

        // 13. putIfAbsent
        map.putIfAbsent(3, "Grapes"); // Won't replace
        map.putIfAbsent(4, "Pineapple");

        // 14. Replace
        map.replace(2, "Kiwi");

        // 15. Clear
        map.clear();
        System.out.println("Map after clear: " + map);
    }
}
