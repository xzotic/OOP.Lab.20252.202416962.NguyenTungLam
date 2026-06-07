package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;
public class DigitalVideoDisc extends Disc implements Playable {
    public static int nbDigitalVideoDiscs = 0;

    //Constructors
    public DigitalVideoDisc(String title) {
        super(0, title, null, 0, null, 0);
        assignId();
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(0, title, category, cost, null, 0);
        assignId();
    }

    public DigitalVideoDisc(String title, String category, String director, float cost) {
        super(0, title, category, cost, director, 0);
        assignId();
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(0, title, category, cost, director, length);
        assignId();
    }

    //helper
    private void assignId() {
        nbDigitalVideoDiscs++;
        setId(nbDigitalVideoDiscs);
    }

    @Override
    public String toString() {
        return "DVD - " + getTitle() + " - " + getCategory() + " - " + getDirector() + " - " + getLength() + ": " + getCost() + " $";
    }

    public boolean isMatch(String title) {
        return getTitle() != null && getTitle().equals(title);
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() > 0) {
            System.out.println("Playing DVD: " + getTitle());
            System.out.println("DVD length: " + getLength());
        } else {
            System.err.println("ERROR: DVD length is non-positive!");
            throw new PlayerException("ERROR: DVD length is non-positive!");
        }
    }
}
