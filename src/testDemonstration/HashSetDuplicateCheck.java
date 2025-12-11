package testDemonstration;

import java.util.HashSet;
import java.util.Set;

public class HashSetDuplicateCheck {

    public static void main(String[] args) {

        Set<String> nameSet = new HashSet<>();

        nameSet.add("Pavan");
        nameSet.add("Ravi");
        nameSet.add("Pavan");
        nameSet.add("Kiran");
        nameSet.add("Ravi");

        System.out.println("HashSet Output :");
        System.out.println(nameSet);
    }
}
