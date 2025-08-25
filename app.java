import java.util.Scanner;

class Item {
    String name;
    int quantity;
    double price;

    public Item(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public void print() {
        System.out.println("Item: " + name + ", Quantity: " + quantity + ", Price: " + price);
    }
}

class Inventory {
    Item[] items;
    int cap;
    int size;

    public Inventory(int cap) {
        items = new Item[cap];
        this.cap = cap;
        this.size = 0;
    }

    public void addItem(Item item) {
        if (size < cap) {
            items[size] = item;
            size++;
        } else {
            System.out.println("Inventory is full");
        }
    }

    public void print() {
        if (size == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print((i + 1) + ". ");
            items[i].print();
        }
    }

    public Item getItem(String name) {
        for (int i = 0; i < size; i++) {
            if (items[i].name.equalsIgnoreCase(name)) {
                return items[i];
            }
        }
        System.out.println("Item not found");
        return null;
    }

    public void updateQuantity(String name, int quantity) {
        Item item = getItem(name);
        if (item != null) {
            item.quantity = quantity;
            System.out.println("Quantity updated successfully.");
        }
    }
}

public class app {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter inventory capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();
        Inventory inventory = new Inventory(capacity);
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    printInventory(inventory);
                    break;
                case 2:
                    addItem(inventory, scanner);
                    break;
                case 3:
                    updateItem(inventory, scanner);
                    break;
                case 4:
                    searchItem(inventory, scanner);
                    break;
                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    public static void printMenu() {
        System.out.println("\n--- Inventory Management Menu ---");
        System.out.println("1. Print all items");
        System.out.println("2. Add new item");
        System.out.println("3. Update item quantity");
        System.out.println("4. Search for item");
        System.out.println("5. Exit");
        System.out.print("Select an option (1-5): ");
    }

    public static void printInventory(Inventory inventory) {
        System.out.println("\nCurrent Inventory:");
        inventory.print();
    }

    public static void addItem(Inventory inventory, Scanner scanner) {
        if (inventory.size >= inventory.cap) {
            System.out.println("Inventory is full. Cannot add new items.");
            return;
        }
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        inventory.addItem(new Item(name, quantity, price));
        System.out.println("Item added successfully.");
    }

    public static void searchItem(Inventory inventory, Scanner scanner) {
        System.out.print("Enter item name to search: ");
        String name = scanner.nextLine();
        Item item = inventory.getItem(name);
        if (item != null) {
            System.out.print("Item found: ");
            item.print();
        }
    }

    public static void updateItem(Inventory inventory, Scanner scanner) {
        System.out.print("Enter item name to update: ");
        String name = scanner.nextLine();
        System.out.print("Enter new quantity: ");
        int newQuantity = scanner.nextInt();
        scanner.nextLine();
        inventory.updateQuantity(name, newQuantity);
    }
}