package hust.soict.hedspi.test.store;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        // Create a new store
        Store store = new Store();

        // Create dvd objects and add them to the store
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King",
                "Animation", "Roger Allers", 87, 19.95f);
        store.addDVD(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars",
                "Science Fiction", "George Lucas", 124, 24.95f);
        store.addDVD(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin",
                "Animation", 18.99f);
        store.addDVD(dvd3);

        DigitalVideoDisc dvd4 = new DigitalVideoDisc("The Avengers",
                "Action", "Joss Whedon", 143, 22.99f);
        store.addDVD(dvd4);

        // Test printStore method
        System.out.println("\n--- Test printStore() method ---");
        store.printStore();

        // Test removeDVD method
        System.out.println("\n--- Test removeDVD() method ---");
        store.removeDVD(dvd2);
        store.printStore();

        // Test removing non-existent DVD
        System.out.println("\n--- Test removeDVD() with non-existent DVD ---");
        DigitalVideoDisc dvdNotInStore = new DigitalVideoDisc("Inception",
                "Science Fiction", "Christopher Nolan", 148, 25.99f);
        store.removeDVD(dvdNotInStore);
    }
}
