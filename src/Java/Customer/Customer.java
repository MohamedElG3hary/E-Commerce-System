package Java.Customer;

public class Customer {

    private float balance;

    public Customer() {
    }

    public Customer(float balance) {
        this.balance = balance;
    }

    public void setBalance(float balance) {
        this.balance += balance;
    }

    public float getBalance() {
        return balance;
    }

    public void withDraw(float cost){

        if(cost<=getBalance()){
            this.balance -=cost ;
        }else{
            System.out.println("Your Balance is Low !! ");
        }

    }
}
