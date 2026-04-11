package Java.Product;

public class Product {

    private String name;
    private float price;
    private int quantity;
    private boolean canExpire;
    private boolean isShippable;
    private double weight;


    public Product() {
    }

    public Product(String name) {
        this.name = name;
    }

    public Product(float price, String name) {
        this.price = price;
        this.name = name;
    }

    public Product(String name, float price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }


    public Product(String name, float price, int quantity, boolean canExpire) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.canExpire = canExpire;
    }

    public Product(String name, float price, int quantity, boolean canExpire, boolean isShippable) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.canExpire = canExpire;
        this.isShippable = isShippable;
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

    public void setCanExpire(boolean canExpire) {
        this.canExpire = canExpire;
    }

    public void setShippable(boolean shippable) {
        isShippable = shippable;
    }

    public void setWeight(double weight) {
        this.weight = weight;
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

    public boolean isCanExpire() {
        return canExpire;
    }

    public void takeProduct(int quantity){
        if(quantity<=getQuantity()){
            this.quantity -=quantity ;
        }else{
            System.out.println("Your Balance is Low !! ");
        }
    }

    public boolean isShippable() {
        return isShippable;
    }

    public double getWeight() {
        return weight;
    }
}
