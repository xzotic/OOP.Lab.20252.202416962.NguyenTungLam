package hust.soict.hedspi.aims.store;

import hust.soict.hedspi.aims.disc.DigitalVideoDisc;

public class Store {
    public static final int MAX_NUMBERS_STORED = 100;
    private DigitalVideoDisc itemsInStore[] = new DigitalVideoDisc[MAX_NUMBERS_STORED];
    private int qtyStored = 0;

    public void addDVD(DigitalVideoDisc disc) {
        if (qtyStored < MAX_NUMBERS_STORED) {
            itemsInStore[qtyStored] = disc;
            qtyStored++;
            System.out.println("The disc " + disc.getTitle() + " has been added to store");
        } else {
            System.out.println("The store is almost full");
        }
    }

    public void removeDVD(DigitalVideoDisc disc) {
        for (int i = 0; i < qtyStored; i++) {
            if (itemsInStore[i] == disc) {
                for (int j = i; j < qtyStored - 1; j++) {
                    itemsInStore[j] = itemsInStore[j + 1];
                }
                itemsInStore[qtyStored - 1] = null;
                qtyStored--;
                System.out.println("The disc " + disc.getTitle() + " has been removed from store");
                return;
            }
        }
        System.out.println("The disc " + disc.getTitle() + " is not found in store");
    }

    public void printStore() {
        System.out.println("*************************STORE*************************");
        System.out.println("Items in Store:");
        for (int i = 0; i < qtyStored; i++) {
            System.out.println((i + 1) + ". " + itemsInStore[i].toString());
        }
        System.out.println("****************************************************");
    }
}
