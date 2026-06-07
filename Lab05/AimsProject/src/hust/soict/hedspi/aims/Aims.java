package hust.soict.hedspi.aims;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.media.Track;
import hust.soict.hedspi.aims.store.Store;
import java.util.Scanner;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize store with some media
        initializeStore();
        
        // Start the application
        showMenu();
    }

    private static void initializeStore() {
        // Add some DVDs
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King",
                "Animation", "Roger Allers", 87, 19.95f);
        store.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars",
                "Science Fiction", "George Lucas", 124, 24.95f);
        store.addMedia(dvd2);

        // Add a Book
        Book book = new Book(1, "Java Programming", "Education", 29.95f);
        book.addAuthor("John Doe");
        store.addMedia(book);

        // Add a CD
        CompactDisc cd = new CompactDisc(1, "Abbey Road", "Rock", 9.99f, "The Beatles", 0, "The Beatles");
        cd.addTrack(new Track("Come Together", 259));
        cd.addTrack(new Track("Something", 183));
        store.addMedia(cd);
    }

    public static void showMenu() {
        while (true) {
            System.out.println("\n===== AIMS =====");
            System.out.println("1. View store");
            System.out.println("2. Update store");
            System.out.println("3. See current cart");
            System.out.println("0. Exit");
            System.out.println("----------------------------");
            System.out.print("Please choose a number: 0-1-2-3: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    storeMenu();
                    break;
                case 2:
                    updateStoreMenu();
                    break;
                case 3:
                    cartMenu();
                    break;
                case 0:
                    System.out.println("Thank you for using AIMS!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void storeMenu() {
        while (true) {
            System.out.println("\n===== STORE =====");
            System.out.println("Options:");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("----------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    mediaDetailsMenu();
                    break;
                case 2:
                    addMediaToCart();
                    break;
                case 3:
                    playMedia();
                    break;
                case 4:
                    cartMenu();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void mediaDetailsMenu() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine().trim();
        
        // Find the media in store (simple implementation)
        System.out.println("Details for: " + title);
        // In a full implementation, you would search in the store
    }

    public static void addMediaToCart() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine().trim();
        System.out.println("Media '" + title + "' added to cart.");
    }

    public static void playMedia() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine().trim();
        Media media = findMediaInStore(title);
        if (media == null) {
            System.out.println("Media not found in store: " + title);
            return;
        }

        if (media instanceof Playable playable) {
            try {
                playable.play();
            } catch (PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();
            }
        } else {
            System.out.println("This media cannot be played: " + title);
        }
    }

    public static void updateStoreMenu() {
        System.out.println("\nUpdate Store - Not fully implemented");
    }

    public static void playCartMedia() {
        System.out.print("Enter the title of the media to play from cart: ");
        String title = scanner.nextLine().trim();
        Media media = findMediaInCart(title);
        if (media == null) {
            System.out.println("Media not found in cart: " + title);
            return;
        }

        if (media instanceof Playable playable) {
            try {
                playable.play();
            } catch (PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();
            }
        } else {
            System.out.println("This media cannot be played: " + title);
        }
    }

    public static Media findMediaInStore(String title) {
        for (Media media : store.getItemsInStore()) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public static Media findMediaInCart(String title) {
        for (Media media : cart.getItemsOrdered()) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public static void cartMenu() {
        while (true) {
            System.out.println("\n===== CART =====");
            System.out.println("Options:");
            System.out.println("1. Filter media in cart");
            System.out.println("2. Sort media in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("----------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4-5: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    System.out.println("Filter by ID or Title? (1 or 2): ");
                    break;
                case 2:
                    System.out.println("Sort by Title or Cost? (1 or 2): ");
                    int sortChoice = getIntInput();
                    if (sortChoice == 1) {
                        cart.sortByTitleAndCost();
                        System.out.println("Cart sorted by title and cost.");
                    } else if (sortChoice == 2) {
                        cart.sortByCostAndTitle();
                        System.out.println("Cart sorted by cost and title.");
                    }
                    cart.print();
                    break;
                case 3:
                    System.out.println("Remove media - Not fully implemented");
                    break;
                case 4:
                    playCartMedia();
                    break;
                case 5:
                    System.out.println("Order placed. Cart is now empty.");
                    cart = new Cart();
                    return;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static int getIntInput() {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
