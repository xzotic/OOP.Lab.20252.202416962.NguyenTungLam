package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected StoreManagerScreen storeManagerScreen;

    public AddItemToStoreScreen(Store store, StoreManagerScreen storeManagerScreen) {
        this.store = store;
        this.storeManagerScreen = storeManagerScreen;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(storeManagerScreen.createMenuBar(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setSize(400, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    protected JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        center.add(createForm(), BorderLayout.CENTER);
        center.add(createButtons(), BorderLayout.SOUTH);
        return center;
    }

    protected abstract JPanel createForm();

    protected JPanel createButtons() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
            addItem();
            storeManagerScreen.refreshScreen();
            dispose();
        });

        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dispose());

        panel.add(btnAdd);
        panel.add(btnCancel);
        return panel;
    }

    protected abstract void addItem();
}