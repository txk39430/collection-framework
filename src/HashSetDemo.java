import java.util.*;

class HashSetDemo {
    public static void main(String[] args) {
        HashSet h = new HashSet();
        h.add("B");
        h.add("C");
        h.add("D");
        h.add("Z");
        h.add(null); // Null insertion  possible
        h.add(10);   // Heterogeneous objects  allowed

        System.out.println(h.add("Z")); // Output: false
        System.out.println(h); // Output: [null, D, B, C, 10, Z]
    }
}