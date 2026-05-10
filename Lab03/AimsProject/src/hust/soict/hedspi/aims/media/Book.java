package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<>();

    public Book() {
    }

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }

    public void addAuthor(String authorName) {
        if (authorName != null && !authorName.isEmpty() && !authors.contains(authorName)) {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (authorName != null && authors.contains(authorName)) {
            authors.remove(authorName);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book - ").append(getTitle()).append(" - ")
          .append(getCategory()).append(" - Authors: ");
        if (authors.isEmpty()) {
            sb.append("No authors");
        } else {
            for (int i = 0; i < authors.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(authors.get(i));
            }
        }
        sb.append(" - ").append(getTitle().length()).append(" tokens - ").append(getCost()).append(" $");
        return sb.toString();
    }
}
