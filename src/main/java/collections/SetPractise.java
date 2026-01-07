package collections;


import java.util.*;

/*

    Set is a Collection that does NOT allow duplicate elements.
     It does not support index-based access.

        null has hashCode = 0
        Stored in bucket index 0
        Only one null allowed

  ✔ Uses equals() and hashCode() to identify duplicates



     . How Set Prevents Duplicates ?
            Calls hashCode()
            If hash matches → calls equals()
            If equals returns true → duplicate rejected
 */
public class SetPractise {

    /*
           HashSet stores the elements by using Hashing mechanism.
           It contains unique elements only.
           This hashSet allows null values.
            It does not maintain insertion order. It inserted elements based on their hashcode.
            HashSet is the best approach for the search operation.
     */
    public static  void  hashSetDemo(){
        Set<String> set = new HashSet<>();
        commonCode(set);
    }


    /*
    Each element is stored as key in LinkedHashMap, with a dummy value (PRESENT).
LinkedHashMap maintains a doubly linked list to remember insertion order.
     */
    public static  void  linkedHashSetDemo(){
        Set<String> set = new LinkedHashSet<>();
        commonCode(set);
    }

    /*
        TreeSet is a Set implementation that stores unique elements in sorted order.
        Internally, it is backed by a TreeMap (specifically, a Red-Black Tree).
        Duplicate elements are not allowed.
        Null elements are not allowed (if natural ordering is used)
     */
    public static  void  treeSetDemo(){
        Set<String> set = new TreeSet<>();
        commonCode(set);
    }



    public static  void main(String arg[]){

        hashSetDemo();
    }

    public static void commonCode(Set<String> set){

        // 2. Add elements
        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Banana"); // Duplicate, will not be added
        set.add(null);     // Allowed, only one null

        System.out.println("HashSet: " + set);

        // 3. Remove element
        set.remove("Mango");
        System.out.println("After removal: " + set);

        // 4. Check if element exists
        System.out.println("Contains Apple? " + set.contains("Apple"));
        System.out.println("Contains Mango? " + set.contains("Mango"));

        // 5. Size
        System.out.println("Size of HashSet: " + set.size());

        // 6. Iterate using for-each
        System.out.println("Iterating HashSet:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        // 7. Iterate using Iterator
        System.out.println("Iterating using Iterator:");
        java.util.Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // 8. Clear HashSet
        set.clear();
        System.out.println("After clear, HashSet: " + set);
    }
}
