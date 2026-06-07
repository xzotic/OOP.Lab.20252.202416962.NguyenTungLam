package hust.soict.hedspi.aims.media;

import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    public Media() {
    }

    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Media other)) {
            return false;
        }
        if (title == null) {
            return other.title == null && Float.compare(cost, other.cost) == 0;
        }
        return title.equals(other.title) && Float.compare(cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + Float.hashCode(cost);
        return result;
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare Media to null");
        }
        if (title == null && other.title == null) {
            return Float.compare(cost, other.cost);
        }
        if (title == null) {
            return -1;
        }
        if (other.title == null) {
            return 1;
        }
        int titleCompare = title.compareTo(other.title);
        if (titleCompare != 0) {
            return titleCompare;
        }
        return Float.compare(cost, other.cost);
    }
}
