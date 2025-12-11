package testDemonstration;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayLlistvsLinkedList {

    public static void main(String[] args) {

        int size = 100000;


        // 1. Adding elements
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

       // It returns the current time of the JVM in nanoseconds
// Used for measuring time differences, NOT for getting the actual clock time
//Extremely precise (better than System.currentTimeMillis())
        long start1 = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
        }
        long end1 = System.nanoTime();
        System.out.println("ArrayList Add Time: " + (end1 - start1));

        long start2 = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }
        long end2 = System.nanoTime();
        System.out.println("LinkedList Add Time: " + (end2 - start2));


        // 2. Get (Random Access)
        start1 = System.nanoTime();
        arrayList.get(size / 2);
        end1 = System.nanoTime();
        System.out.println("ArrayList Get Time: " + (end1 - start1));

        start2 = System.nanoTime();
        linkedList.get(size / 2);
        end2 = System.nanoTime();
        System.out.println("LinkedList Get Time: " + (end2 - start2));


        // 3. Remove from middle

        start1 = System.nanoTime();
        arrayList.remove(size / 2);
        end1 = System.nanoTime();
        System.out.println("ArrayList Remove Time: " + (end1 - start1));

        start2 = System.nanoTime();
        linkedList.remove(size / 2);
        end2 = System.nanoTime();
        System.out.println("LinkedList Remove Time: " + (end2 - start2));
    }

}