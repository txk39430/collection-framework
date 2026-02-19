import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "C++");
        map.put(null, "NullKey");
        map.put(4, null);
        map.put(3, "Hi");

        System.out.println("HashMap elements:");
        System.out.println(map);
    }
}
