package Java.Cart;

import Java.Product.Product;

import java.util.ArrayList;

public class Cart {

    private ArrayList<Product>products;
    private int noOfProduct;


    public Cart() {
        this.noOfProduct =0;
        this.products = new ArrayList<>();
    }



    public void add(Product product ,int quantity ){

        int productQuantity = product.getQuantity();
        //check before add to cart to 2 condition
        // 1 - availability of product
        // 2 - could take # of quantities of this product

        if(quantity<=productQuantity) {


            for (int i = 1; i <= quantity; i++) {

                products.add(product);
                noOfProduct++;
            }
        }else {
            System.out.println("Stock is small !!!");
        }

    }


    public ArrayList<Product> listOfProducts(){
        return products;
    }


    public int getNoOfProduct(){
        return noOfProduct;
    }




}
