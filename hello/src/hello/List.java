package hello;
import java.util.ArrayList;

public class List {
	public static void removeItem(ArrayList<Integer> list, int item) {
        if (list.contains(item)) {
            list.remove(Integer.valueOf(item));
            System.out.println(item + " removed from the list.");
        } else {
            System.out.println(item + " not found in the list.");
        }
    }

}
