

import Java.Cart.Cart;
import Java.Customer.Customer;
import Java.FawryShippingService.FawryShippingService;
import Java.Product.Product;
import Java.ShippingService.ShippingService;

import java.util.ArrayList;


public class Main {

    public static void checkout(Customer customer, Cart cart) {

        ShippingService shippingService = new FawryShippingService();

        if (!cart.listOfProducts().isEmpty()) {


            double totalWeight = shippingService.getWeight(cart.listOfProducts());
            System.out.println("** Shipment notice **");

            ArrayList<String> visited = new ArrayList<>();

            for (Product i : cart.listOfProducts()) {

                if (visited.contains(i.getName())) continue;

                int count = 0;
                double totalItemWeight = 0;

                for (Product j : cart.listOfProducts()) {
                    if (j.getName().equals(i.getName())) {
                        count++;
                        if (j.isShippable()) {

                            totalItemWeight += j.getWeight();
                        }
                    }
                }
                if (i.isShippable()) {
                    System.out.println(count + "x " + i.getName() + "  " + totalItemWeight + " g");
                } else {
                    System.out.println(count + "x " + i.getName() + "  ");
                }


                visited.add(i.getName());
            }

            System.out.println("Total package weight " + totalWeight / 1000 + " kg");


            int subTotal = 0;
            System.out.println("** Checkout receipt **");

            for (String name : visited) {

                int count = 0;
                float totalPrice = 0;

                for (Product p : cart.listOfProducts()) {
                    if (p.getName().equals(name)) {
                        count++;
                        totalPrice += p.getPrice();
                    }
                }

                System.out.println(count + "x " + name + "  " + totalPrice);

                subTotal += totalPrice;
            }


            int shippingFees = 50;
            int amount = subTotal + shippingFees;
            System.out.println("----------------------");
            System.out.println("Subtotal" + "       " + subTotal);
            System.out.println("Shipping" + "       " + shippingFees);
            System.out.println("Amount" + "       " + amount);
            System.out.println("----------------------");

            customer.withDraw(amount);
            System.out.println("Customer Balance : " + customer.getBalance());
        } else {
            System.out.println("Cart is Empty !!!");
        }


    }


    public static void main(String[] args) {
        Product cheese = new Product("Cheese", 100, 2, true, true);
        Product biscuits = new Product("Biscuits", 150, 1, true, true);


        cheese.setWeight(200);
        biscuits.setWeight(700);

        Customer mohamed = new Customer(500);

        Cart cart = new Cart();

        cart.add(cheese, 2);
        cart.add(biscuits, 1);


        checkout(mohamed, cart);


    }
}