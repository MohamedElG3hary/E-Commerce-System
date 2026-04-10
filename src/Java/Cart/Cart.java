package Java.Cart;

import Java.Product.Product;

import java.util.ArrayList;

public class Cart {

    private ArrayList<Product>products;


    public Cart() {
        this.products = new ArrayList<>();
    }



    public void add(Product product ,int quantity ){

        //check before add to cart to 2 condition
        // 1 - availability of product
        // 2 - could take # of quantities of this product

        if(products.contains(products)&&product.getQuantity()<=quantity){

        }else{

            if(!products.contains(product)){
                System.out.println("Product has not exist !! ");
            }else{
                System.out.println("Quantity has available is smaller than You Want !! , Choose Quantity smaller .");
            }
        }

    }


}
