package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.store.Store;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ViewStoreController {
    @FXML
    private GridPane gridPane;

    private Store store;
    private Cart cart;

    public ViewStoreController(Store store) {
        this.store = store;
    }

    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        if (store == null || gridPane == null) {
            return;
        }

        final String ITEM_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Item.fxml";
        int column = 0;
        int row = 1;

        for (int i = 0; i < store.getItemsInStore().size(); i++) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader();
                URL itemFxmlUrl = getClass().getResource(ITEM_FXML_FILE_PATH);
                if (itemFxmlUrl == null) {
                    Path itemPath = Paths.get("src", "hust", "soict", "hedspi", "aims", "screen", "customer", "view", "Item.fxml");
                    itemFxmlUrl = itemPath.toUri().toURL();
                }
                fxmlLoader.setLocation(itemFxmlUrl);
                ItemController itemController = new ItemController(cart);
                fxmlLoader.setController(itemController);
                AnchorPane anchorPane = fxmlLoader.load();
                itemController.setData(store.getItemsInStore().get(i));

                if (column == 3) {
                    column = 0;
                    row++;
                }

                gridPane.add(anchorPane, column++, row);
                GridPane.setMargin(anchorPane, new Insets(20, 10, 10, 10));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void btnViewCartPressed(ActionEvent event) {
        try {
            final String CART_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Cart.fxml";

            URL fxmlUrl = getClass().getResource(CART_FXML_FILE_PATH);
            if (fxmlUrl == null) {
                Path path = Paths.get("src", "hust", "soict", "hedspi", "aims", "screen", "customer", "view", "Cart.fxml");
                fxmlUrl = path.toUri().toURL();
            }

            FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
            CartController cartController = new CartController(store, cart);
            fxmlLoader.setController(cartController);
            Parent root = fxmlLoader.load();

            // get current stage from event source
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cart");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
