package hust.soict.hedspi.test.cart;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;

public class CartTest {
    public static void main(String[] args) {
        // Create a new cart
        Cart cart = new Cart();

        // Create dvd objects and add them to the cart
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King",
                "Animation", "Roger Allers", 87, 19.95f);
        cart.addDigitalVideoDisc(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars",
                "Science Fiction", "George Lucas", 124, 24.95f);
        cart.addDigitalVideoDisc(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin",
                "Animation", 18.99f);
        cart.addDigitalVideoDisc(dvd3);

        // Test print method
        System.out.println("\n--- Test print() method ---");
        cart.print();

        // Test searchById method
        System.out.println("\n--- Test searchById() method ---");
        Media foundMedia = cart.searchById(1);
        if (foundMedia != null && foundMedia instanceof DigitalVideoDisc) {
            System.out.println("Found DVD with ID 1: " + foundMedia.toString());
        } else {
            System.out.println("DVD with ID 1 not found");
        }

        // Test searchByTitle method
        System.out.println("\n--- Test searchByTitle() method ---");
        cart.searchByTitle("Aladdin");

        System.out.println("\n--- Test searchByTitle() with no match ---");
        cart.searchByTitle("Inception");

        // Test removeDigitalVideoDisc and print again
        System.out.println("\n--- Test removeDigitalVideoDisc() ---");
        cart.removeDigitalVideoDisc(dvd2);
        cart.print();

        // Test totalCost
        System.out.println("\n--- Test totalCost() ---");
        System.out.println("Total cost after removal: " + cart.totalCost());
    }
}
