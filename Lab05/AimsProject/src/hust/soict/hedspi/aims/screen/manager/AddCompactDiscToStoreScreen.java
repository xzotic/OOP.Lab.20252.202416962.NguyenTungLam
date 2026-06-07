package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfArtist;
    private JTextField tfDirector;
    private JTextField tfCost;

    public AddCompactDiscToStoreScreen(Store store, StoreManagerScreen storeManagerScreen) {
        super(store, storeManagerScreen);
        setTitle("Add CD to Store");
    }

    @Override
    protected JPanel createForm() {
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tfTitle    = new JTextField();
        tfCategory = new JTextField();
        tfArtist   = new JTextField();
        tfDirector = new JTextField();
        tfCost     = new JTextField();

        form.add(new JLabel("Title:"));    form.add(tfTitle);
        form.add(new JLabel("Category:")); form.add(tfCategory);
        form.add(new JLabel("Artist:"));   form.add(tfArtist);
        form.add(new JLabel("Director:")); form.add(tfDirector);
        form.add(new JLabel("Cost ($):")); form.add(tfCost);

        return form;
    }

    @Override
    protected void addItem() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            String artist   = tfArtist.getText().trim();
            String director = tfDirector.getText().trim();
            float cost      = Float.parseFloat(tfCost.getText().trim());

            CompactDisc cd = new CompactDisc(0, title, category, cost, director, 0, artist);
            store.addMedia(cd);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format. Please check Cost field.");
        }
    }
}