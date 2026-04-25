import java.util.ArrayList;
import java.util.HashMap;

public class OrderManager {
    public static HashMap<Integer, ArrayList<String>> tableOrders = new HashMap<>();

    public static void addItem(int tableNum, String item) {
        if (!tableOrders.containsKey(tableNum)) {
            tableOrders.put(tableNum, new ArrayList<>());
        }
        tableOrders.get(tableNum).add(item);
    }

    public static ArrayList<String> getItems(int tableNum) {
        if (tableOrders.containsKey(tableNum)) {
            return tableOrders.get(tableNum);
        }
        return new ArrayList<>();
    }
}