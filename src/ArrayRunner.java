import java.util.ArrayList;
import java.util.Collection;

public class ArrayRunner {
    public static void main(String[] args) {
       // Object[] obj = {"we", 1, "sdfg"};

        Collection collection = new ArrayList(50);
        collection.add("java developer");
        collection.add("sneha");
        System.out.println(collection);
    }
}
