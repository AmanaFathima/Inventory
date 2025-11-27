public class Item {
    String itemId, name, category, expiryDate;
    int quantity;

    public Item(String itemId, String name, String category, int quantity, String expiryDate) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }
}
