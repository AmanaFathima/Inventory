import java.util.List;

public class AlertManager {
    public void checkLowStock(List<Item> items) {
        for (Item item : items) {
            if (item.quantity <= 10) {
                System.out.println(" Low stock: " + item.name + " - " + item.quantity + " units");
            }
        }
    }

    public void checkExpiry(List<Item> items, String today) {
        for (Item item : items) {
            if (item.expiryDate.compareTo(today) <= 0) {
                System.out.println(" Expired: " + item.name + " (expired on " + item.expiryDate + ")");
            }
        }
    }
}


