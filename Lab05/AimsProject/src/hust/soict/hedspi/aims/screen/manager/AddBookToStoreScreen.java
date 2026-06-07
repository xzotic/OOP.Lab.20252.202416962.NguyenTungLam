package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfAuthors;
    private JTextField tfCost;

    public AddBookToStoreScreen(Store store, StoreManagerScreen storeManagerScreen) {
        super(store, storeManagerScreen);
        setTitle("Add Book to Store");
    }

    @Override
    protected JPanel createForm() {
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tfTitle    = new JTextField();
        tfCategory = new JTextField();
        tfAuthors  = new JTextField();
        tfCost     = new JTextField();

        form.add(new JLabel("Title:"));                    form.add(tfTitle);
        form.add(new JLabel("Category:"));                 form.add(tfCategory);
        form.add(new JLabel("Authors (comma-separated):")); form.add(tfAuthors);
        form.add(new JLabel("Cost ($):"));                 form.add(tfCost);

        return form;
    }

    @Override
    protected void addItem() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            float cost      = Float.parseFloat(tfCost.getText().trim());

            Book book = new Book(0, title, category, cost);

            String authorsInput = tfAuthors.getText().trim();
            if (!authorsInput.isEmpty()) {
                String[] authors = authorsInput.split(",");
                for (String author : authors) {
                    book.addAuthor(author.trim());
                }
            }

            store.addMedia(book);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format. Please check Cost field.");
        }
    }
}