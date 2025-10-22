import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException  {
        Inventory inv = new Inventory();
        Inventory.loadFromFile();

        Scanner sc = new Scanner(System.in);

        boolean continueProgram = true;

        while(continueProgram){
            System.out.println("\n==== INVENTORY MANAGEMENT ====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Save & Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    Inventory.addProduct(new Product(id, name, price, qty));
                    Inventory.saveToFile();

                }
                case 2 -> Inventory.viewProducts();
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Product p = Inventory.searchProduct(id);
                    if (p != null) System.out.println(p);
                    else System.out.println(" Product not found!");
                }
                case 4 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Inventory.deleteProduct(id);
                    Inventory.saveToFile();
                }
                case 5 -> {
                    Inventory.saveToFile();
                    System.out.println(" Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
            System.out.print("\nDo you want to perform another operation? (yes/no): ");
            sc.nextLine();
            String answer = sc.nextLine().trim().toLowerCase();

            if (!answer.equals("yes") && !answer.equals("y")) {
                continueProgram = false;
                Inventory.saveToFile();
                System.out.println(" Exiting Inventory... ");
            }

        }
        sc.close();
    }
}
