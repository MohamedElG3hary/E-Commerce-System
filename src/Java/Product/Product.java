package Java.Product;

public class Product {

    private String name;
    private float price;
    private int quantity;
    private boolean isExpire;


    public Product() {
    }

    public Product(String name, float price, int quantity, boolean isExpire) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.isExpire = isExpire;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity += quantity;
    }

    public void setExpire(boolean expire) {
        isExpire = expire;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isExpire() {
        return isExpire;
    }
}
