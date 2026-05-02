import java.util.*;

// Product Interface
interface Product {
    void displayDetails();
}

// Legacy class
class LegacyItem {
    private String itemId;
    private String description;

    public LegacyItem(String itemId, String description) {
        this.itemId = itemId;
        this.description = description;
    }

    public void print() {
        System.out.println("Legacy Item -> ID: " + itemId + ", Description: " + description);
    }
}

// Adapter
class ProductAdapter implements Product {
    private LegacyItem legacyItem;

    public ProductAdapter(LegacyItem legacyItem) {
        this.legacyItem = legacyItem;
    }

    public void displayDetails() {
        legacyItem.print();
    }
}

// New Product
class NewProduct implements Product {
    private String name;

    public NewProduct(String name) {
        this.name = name;
    }

    public void displayDetails() {
        System.out.println("New Product -> Name: " + name);
    }
}

// Singleton
class InventoryManager {
    private static InventoryManager instance;
    private List<Product> productList;

    private InventoryManager() {
        productList = new ArrayList<>();
    }

    public static synchronized InventoryManager getInstance() {
        if (instance == null) {
            instance = new InventoryManager();
        }
        return instance;
    }

    public void addProduct(Product product) {
        productList.add(product);
    }

    public Iterator<Product> returnInventory() {
        return productList.iterator();
    }
}

// Main class
public class InventorySystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventoryManager manager = InventoryManager.getInstance();
        int choice = 0;

        do {
            System.out.println("\n===== Inventory Menu =====");
            System.out.println("1. Add New Product");
            System.out.println("2. Add Legacy Product");
            System.out.println("3. Display Inventory");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter product name: ");
                        String name = sc.nextLine();
                        manager.addProduct(new NewProduct(name));
                        break;

                    case 2:
                        System.out.print("Enter ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter description: ");
                        String desc = sc.nextLine();
                        manager.addProduct(new ProductAdapter(new LegacyItem(id, desc)));
                        break;

                    case 3:
                        Iterator<Product> it = manager.returnInventory();
                        while (it.hasNext()) {
                            it.next().displayDetails();
                        }
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input!");
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }
}