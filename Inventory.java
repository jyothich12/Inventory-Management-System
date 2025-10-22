import java.io.*;
import java.util.*;

public class Inventory {

    private static ArrayList<Product> products = new ArrayList<>();

    public static void addProduct(Product p) {
        products.add(p);
        System.out.println("Product added successfully!");
    }

    public static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println("ID   Name      Price      Qty");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static Product searchProduct(int id) {
        for (Product p : products) {
            if (p.getid() == id) {
                return p;
            }
        }
        return null;
    }

    public static void deleteProduct(int id) {
        Product p = searchProduct(id);
        if (p != null) {
            products.remove(p);
            System.out.println("Product deleted.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public static void saveToFile() throws IOException {
        FileWriter fw = new FileWriter("inventory.txt");
        for (Product p : products) {
            fw.write(p.getid() + "," + p.getname() + "," + p.getprice() + "," + p.getquantity() + "\n");
        }
        fw.close();
        System.out.println("Inventory saved");
    }

    public static void loadFromFile() throws IOException {
        File file = new File("inventory.txt");
        if (!file.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            int id = Integer.parseInt(data[0]);
            String name = data[1];
            double price = Double.parseDouble(data[2]);
            int qty = Integer.parseInt(data[3]);
            products.add(new Product(id, name, price, qty));
        }
    br.close();
    System.out.println(" Inventory loaded!");

    }

}


