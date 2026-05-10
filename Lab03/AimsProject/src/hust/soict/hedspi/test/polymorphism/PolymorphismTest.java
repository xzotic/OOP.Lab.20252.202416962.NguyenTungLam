package hust.soict.hedspi.aims.test.polymorphism;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Track;
import java.util.ArrayList;
import java.util.List;

public class PolymorphismTest {
    public static void main(String[] args) {
        // Create an ArrayList of Media
        List<Media> mediae = new ArrayList<>();

        // Create some media objects
        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King",
                "Animation", "Roger Allers", 87, 19.95f);

        Book book = new Book(1, "Java Programming", "Education", 29.95f);
        book.addAuthor("John Doe");
        book.addAuthor("Jane Smith");

        CompactDisc cd = new CompactDisc(1, "Abbey Road", "Rock", 9.99f, "The Beatles", 0, "The Beatles");
        cd.addTrack(new Track("Come Together", 259));
        cd.addTrack(new Track("Something", 183));
        cd.addTrack(new Track("Maxwell's Silver Hammer", 207));

        // Add media to the list
        mediae.add(dvd);
        mediae.add(book);
        mediae.add(cd);

        // Iterate through the list and print out the information of the media by using toString() method
        System.out.println("=== Polymorphism with toString() ===\n");
        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}
