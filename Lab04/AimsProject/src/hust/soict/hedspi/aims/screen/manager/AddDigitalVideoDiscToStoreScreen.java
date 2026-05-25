package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfDirector;
    private JTextField tfLength;
    private JTextField tfCost;

    public AddDigitalVideoDiscToStoreScreen(Store store, StoreManagerScreen storeManagerScreen) {
        super(store, storeManagerScreen);
        setTitle("Add DVD to Store");
    }

    @Override
    protected JPanel createForm() {
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tfTitle    = new JTextField();
        tfCategory = new JTextField();
        tfDirector = new JTextField();
        tfLength   = new JTextField();
        tfCost     = new JTextField();

        form.add(new JLabel("Title:"));    form.add(tfTitle);
        form.add(new JLabel("Category:")); form.add(tfCategory);
        form.add(new JLabel("Director:")); form.add(tfDirector);
        form.add(new JLabel("Length (min):")); form.add(tfLength);
        form.add(new JLabel("Cost ($):")); form.add(tfCost);

        return form;
    }

    @Override
    protected void addItem() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            String director = tfDirector.getText().trim();
            int length      = tfLength.getText().trim().isEmpty() ? 0 : Integer.parseInt(tfLength.getText().trim());
            float cost      = Float.parseFloat(tfCost.getText().trim());

            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format. Please check Length and Cost fields.");
        }
    }
}