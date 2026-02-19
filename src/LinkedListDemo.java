import java.util.*;

class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        l.add("durga");
        l.add(30);
        l.add(null);
        l.add("kolluru");
        l.set(0, "hi");
        l.add(0, "teju");
        l.removeLast();
        l.addFirst("CCC");
        System.out.println(l);
    }
}