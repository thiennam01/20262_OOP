package hust.soict.dsai.test.cart;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {

        Cart cart = new Cart();

        // Tạo DVD
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King");
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars");
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin");

        // Test add
        cart.addDigitalVideoDisc(dvd1);
        cart.addDigitalVideoDisc(dvd2, dvd3); // test overloading

        // Test print
        cart.print();

        // Test search theo title
        System.out.println("\nSearch by title:");
        cart.searchByTitle("Star Wars");

        // Test search theo id
        System.out.println("\nSearch by ID:");
        DigitalVideoDisc found = cart.searchById(2);
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Not found");
        }

        // Test remove
        cart.removeDigitalVideoDisc(dvd2);
        System.out.println("\nAfter remove:");
        cart.print();
    }
}