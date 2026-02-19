import java.util.*;

class LinkedHashSetDemo {
    public static void main(String[] args) {

        LinkedHashSet h = new LinkedHashSet();

        h.add("B");
        h.add("C");
        h.add("D");
        h.add("Z");
        h.add(null);
        h.add(10);

        // Trying to add a duplicate element
        // Returns false and the set remains unchanged
        System.out.println(h.add("Z")); // Output: false

        // the insertion order IS preserved
        System.out.println(h); // [B, C, D, Z, null, 10]
    }
}