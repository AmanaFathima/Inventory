  import java.util.*;

public class ReportGenerator {
    public void generateReport(List<Item> items) {
        System.out.println("\n Inventory Report:");
        for (Item item : items) {
            System.out.printf("%s | %s | Qty: %d | Expiry: %s\n",
                    item.itemId, item.name, item.quantity, item.expiryDate);
        }
    }

    public void showSortedByExpiry(List<Item> items) {
        PriorityQueue<Item> pq = new PriorityQueue<>(Comparator.comparing(i -> i.expiryDate));
        pq.addAll(items);
        System.out.println("\n Sorted by Expiry Date:");
        while (!pq.isEmpty()) {
            Item i = pq.poll();
            System.out.printf("%s | %s | Qty: %d | Expiry: %s\n",
                    i.itemId, i.name, i.quantity, i.expiryDate);
        }
    }
}


