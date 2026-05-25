package hust.soict.hedspi.aims.store;

import hust.soict.hedspi.aims.media.Media;
import java.util.ArrayList;
import java.util.List;

public class Store {
    public static final int MAX_NUMBERS_STORED = 100;
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot add null media");
            return;
        }
        if (itemsInStore.size() < MAX_NUMBERS_STORED) {
            itemsInStore.add(media);
            System.out.println("The media " + media.getTitle() + " has been added to store");
        } else {
            System.out.println("The store is almost full");
        }
    }

    public void addDVD(Media media) {
        addMedia(media);
    }

    public void removeMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot remove null media");
            return;
        }
        if (itemsInStore.remove(media)) {
            System.out.println("The media " + media.getTitle() + " has been removed from store");
        } else {
            System.out.println("The media " + media.getTitle() + " is not found in store");
        }
    }

    public void removeDVD(Media media) {
        removeMedia(media);
    }

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }

    public void printStore() {
        System.out.println("*************************STORE*************************");
        System.out.println("Items in Store:");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i).toString());
        }
        System.out.println("****************************************************");
    }
}