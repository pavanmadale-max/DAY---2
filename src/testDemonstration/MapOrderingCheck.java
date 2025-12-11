package testDemonstration;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;

public class MapOrderingCheck {

    public static void main(String[] args) {

        // HashMap (NO ORDER)
        Map<Integer, String> hashMapTest = new HashMap<>();
        hashMapTest.put(30, "Apple");
        hashMapTest.put(10, "Banana");
        hashMapTest.put(20, "Cherry");

        System.out.println("HashMap Output (Unordered):");
        System.out.println(hashMapTest);  // Random order


        // TreeMap (SORTED ORDER)
        Map<Integer, String> treeMapTest = new TreeMap<>();
        treeMapTest.put(30, "Apple");
        treeMapTest.put(10, "Banana");
        treeMapTest.put(20, "Cherry");

        System.out.println("TreeMap Output (Sorted by Key):");
        System.out.println(treeMapTest);
    }
}
