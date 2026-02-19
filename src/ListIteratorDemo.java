import java.util.*;

class ListIteratorDemo {
    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        l.add("balakrishna");
        l.add("venki");
        l.add("chiru");
        l.add("nag");
        System.out.println(l); // [balakrishna, venki, chiru, nag]

        ListIterator ltr = l.listIterator();
        while (ltr.hasNext()) {
            String s = (String) ltr.next();

            if (s.equals("venki")) {
                ltr.remove(); // Removes "venki"
            }
            else if (s.equals("nag")) {
                ltr.add("chaitu"); // Adds "chaitu" after "nag"
            }
            else if (s.equals("chiru")) {
                ltr.set("charan"); // Replaces "chiru" with "charan"
            }
        }
        System.out.println(l);
    }
}