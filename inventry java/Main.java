import java.util.*;
import java.io.*;

public class Main {

    public static int safeInput(Scanner sc) {
        while (true) {
            System.out.print("Choice: ");
            if (sc.hasNextLine()) {
                String input = sc.nextLine().trim();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println(" Please enter a valid number.");
                }
            } else {
                System.out.println(" Input stream closed unexpectedly.");
                return -1;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in); //  Shared scanner

        if (!Authenticator.login(sc)) {
            System.out.println("Access Denied.");
            return;
        }

        InventoryManager inv = new InventoryManager();
        AlertManager alert = new AlertManager();
        ReportGenerator report = new ReportGenerator();

        String filename = "inventory.txt";
        inv.loadFromFile(filename);
        String today = "2025-07-09";

        int choice;
        do {
            System.out.println("\n========= Hospital Inventory System =========");
            System.out.println("1. Add Item");
            System.out.println("2. Search Item");
            System.out.println("3. Update Quantity");
            System.out.println("4. Remove Item");
            System.out.println("5. View Inventory Report");
            System.out.println("6. Show Alerts");
            System.out.println("7. Sort by Expiry Date");
            System.out.println("0. Exit");

            choice = safeInput(sc);
            if (choice == -1) break;

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    if (!sc.hasNextLine()) break;
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    if (!sc.hasNextLine()) break;
                    String name = sc.nextLine();
                    System.out.print("Category: ");
                    if (!sc.hasNextLine()) break;
                    String cat = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = safeInput(sc);
                    if (qty == -1) break;
                    System.out.print("Expiry Date (YYYY-MM-DD): ");
                    if (!sc.hasNextLine()) break;
                    String exp = sc.nextLine();
                    inv.addItem(new Item(id, name, cat, qty, exp));
                    System.out.println(" Item added.");
                    break;

                case 2:
                    System.out.print("Enter Item ID: ");
                    if (!sc.hasNextLine()) break;
                    Item item = inv.searchItem(sc.nextLine());
                    if (item != null)
                        System.out.println(" Found: " + item.name + " | Qty: " + item.quantity + " | Expiry: " + item.expiryDate);
                    else
                        System.out.println(" Item not found.");
                    break;

                case 3:
                    System.out.print("Item ID: ");
                    if (!sc.hasNextLine()) break;
                    id = sc.nextLine();
                    System.out.print("New Quantity: ");
                    qty = safeInput(sc);
                    if (qty == -1) break;
                    inv.updateQuantity(id, qty);
                    System.out.println(" Quantity updated.");
                    break;

                case 4:
                    System.out.print("Item ID to remove: ");
                    if (!sc.hasNextLine()) break;
                    inv.removeItem(sc.nextLine());
                    System.out.println(" Item removed.");
                    break;

                case 5:
                    report.generateReport(inv.getAllItems());
                    break;

                case 6:
                    alert.checkLowStock(inv.getAllItems());
                    alert.checkExpiry(inv.getAllItems(), today);
                    break;

                case 7:
                    report.showSortedByExpiry(inv.getAllItems());
                    break;

                case 0:
                    inv.saveToFile(filename);
                    System.out.println(" Inventory saved. Exiting...");
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
