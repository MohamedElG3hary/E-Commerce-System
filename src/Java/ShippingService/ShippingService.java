package Java.ShippingService;

import Java.Cart.Cart;
import Java.Customer.Customer;
import Java.Product.Product;

import java.util.ArrayList;

public interface ShippingService {



    public String getName();
    public double getWeight( ArrayList<Product>products);






}
