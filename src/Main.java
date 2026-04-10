

import java.util.Scanner;
public class Main {
    public static Scanner inputUser = new Scanner(System.in);

    public static void  firstMenu(){
        System.out.println("**********************");
        System.out.println("1 - Owner ");
        System.out.println("2 - Customer ");
        System.out.println("3 - Close ");
        System.out.println("**********************");
    }


    public static void main(String[] args) {


        int choice ;

        do {

            choice = inputUser.nextInt();



        }while (choice!=3);




    }
}