package Java.FawryShippingService;

import Java.Cart.Cart;
import Java.Customer.Customer;
import Java.Product.Product;
import Java.ShippingService.ShippingService;

import java.util.ArrayList;

public class FawryShippingService implements ShippingService {

    private Product product;

    @Override
    public String getName() {
        return product.getName();
    }


    @Override

    public double getWeight(ArrayList<Product>products) {

        double totalWeight = 0;

        for(Product i : products) {

            if (i.isShippable()) {
                totalWeight += i.getWeight();
            }
        }


        return totalWeight;

    }






}
