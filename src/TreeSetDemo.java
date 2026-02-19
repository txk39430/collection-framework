import java.util.*;

class MyComparator implements Comparator {
    public int compare(Object obj1, Object obj2) {
        Integer i1 = (Integer)obj1;
        Integer i2 = (Integer)obj2;
        // return i1.compareTo(i2);    // [0, 10, 15, 20] Ascending Order
        // return -i1.compareTo(i2);   // [20, 15, 10, 0] Descending Order
        // return i2.compareTo(i1);    // [20, 15, 10, 0] Descending Order
        // return -i2.compareTo(i1);   // [0, 10, 15, 20] Ascending Order
        // return +1;                  // [10, 0, 15, 20, 20] Insertion Order
        // return -1;                  // [20, 20, 15, 0, 10] Reverse of Insertion Order
        return 0;                      // [10] Only first element inserted (others are duplicates)
    }
}

class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet t = new TreeSet(new MyComparator());

        t.add(10);
        t.add(0);
        t.add(15);
        t.add(20);
        t.add(20); // Duplicate value

        System.out.println(t);
    }
}