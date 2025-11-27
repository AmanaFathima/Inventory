import java.io.*;
import java.util.*;

public class InventoryManager {
    private Map<String, Item> inventory = new HashMap<>();

    public void addItem(Item item) {
        inventory.put(item.itemId, item);
    }

    public void updateQuantity(String itemId, int qty) {
        if (inventory.containsKey(itemId)) {
            inventory.get(itemId).quantity = qty;
        } else {
            System.out.println("Item not found.");
        }
    }

    public void removeItem(String itemId) {
        inventory.remove(itemId);
    }

    public Item searchItem(String itemId) {
        return inventory.get(itemId);
    }

    public List<Item> getAllItems() {
        return new ArrayList<>(inventory.values());
    }

    public void saveToFile(String filename) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        for (Item item : inventory.values()) {
            writer.write(item.itemId + "," + item.name + "," + item.category + "," + item.quantity + "," + item.expiryDate);
            writer.newLine();
        }
        writer.close();
    }

    public void loadFromFile(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) return;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            addItem(new Item(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]));
        }
        reader.close();
    }
}


