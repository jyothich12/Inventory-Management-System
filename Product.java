public class Product {
    int id;
    String name;
    double price;
    int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getid() {
        return id;
    }

    public String getname() {
        return name;
    }

    public double getprice() {
        return price;
    }

    public int getquantity() {
        return quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setquantity(int quantity) {
        this.quantity = quantity;
    }

    public String toString() {
        return String.format("%d %s %.2f %d", id, name, price, quantity);
    }
}




