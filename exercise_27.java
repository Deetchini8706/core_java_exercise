import java.util.*;

class LambdaDemo {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("Mango");
        list.add("Apple");
        list.add("Orange");

        Collections.sort(list, (a, b) -> a.compareTo(b));

        System.out.println(list);
    }
}