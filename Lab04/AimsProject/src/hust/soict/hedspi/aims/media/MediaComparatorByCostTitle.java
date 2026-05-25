package hust.soict.hedspi.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        // First compare by cost (higher cost first)
        int costCompare = Float.compare(m2.getCost(), m1.getCost());
        if (costCompare != 0) {
            return costCompare;
        }
        // If costs are equal, compare by title (alphabetical)
        return m1.getTitle().compareTo(m2.getTitle());
    }
}
