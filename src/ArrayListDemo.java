import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");   // duplicate allowed
        list.add(null);     // null allowed

        System.out.println("ArrayList elements:");
        System.out.println(list);
        System.out.println("Element at index 1: " + list.get(1));
        list.set(1, "Spring");
        System.out.println("After update: " + list);

        list.remove("C++");
        System.out.println("After removal: " + list);

        System.out.println("Size: " + list.size());

        System.out.println("Using for-each loop:");
        for (String s : list) {
            System.out.println(s);
        }

        System.out.println("Using Iterator:");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        Collections.sort(list);
        System.out.println("Sorted ArrayList: " + list);
    }
}
