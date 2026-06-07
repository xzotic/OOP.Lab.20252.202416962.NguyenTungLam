package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.function.Predicate;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CartController {
    @FXML
    private TableView<Media> tblMedia;

    @FXML
    private TableColumn<Media, Integer> colMediaId;

    @FXML
    private TableColumn<Media, String> colMediaTitle;

    @FXML
    private TableColumn<Media, String> colMediaCategory;

    @FXML
    private TableColumn<Media, Float> colMediaCost;

    @FXML
    private Label costLabel;

    @FXML
    private Button btnPlay;

    @FXML
    private Button btnRemove;

    @FXML
    private TextField tfFilter;

    @FXML
    private RadioButton radioBtnFilterId;

    @FXML
    private RadioButton radioBtnFilterTitle;

    private FilteredList<Media> filteredList;

    private Cart cart;
    private Store store;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

        // hide buttons initially
        if (btnPlay != null) btnPlay.setVisible(false);
        if (btnRemove != null) btnRemove.setVisible(false);

        if (cart != null && cart.getItemsOrdered() != null) {
            // wrap the observable list in a FilteredList for filtering support
            filteredList = new FilteredList<>(cart.getItemsOrdered(), p -> true);
            tblMedia.setItems(filteredList);
            costLabel.setText(cart.totalCost() + " $");
        }

        // add selection listener to update button bar
        tblMedia.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Media>() {
            @Override
            public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
                updateButtonBar(newValue);
            }
        });

        // add filter text listener
        if (tfFilter != null) {
            tfFilter.textProperty().addListener((observable, oldValue, newValue) -> {
                showFilteredMedia(newValue);
            });
        }
    }

    private void updateButtonBar(Media media) {
        if (media == null) {
            if (btnPlay != null) btnPlay.setVisible(false);
            if (btnRemove != null) btnRemove.setVisible(false);
        } else {
            if (btnRemove != null) btnRemove.setVisible(true);
            if (media instanceof Playable) {
                if (btnPlay != null) btnPlay.setVisible(true);
            } else {
                if (btnPlay != null) btnPlay.setVisible(false);
            }
        }
    }

    @FXML
    public void btnPlayPressed() {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (hust.soict.hedspi.aims.exception.PlayerException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void btnRemovePressed() {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null && cart != null) {
            cart.removeMedia(media);
            // ObservableList backing tblMedia updates automatically
            costLabel.setText(cart.totalCost() + " $");
        }
    }

    @FXML
    public void btnViewStorePressed(ActionEvent event) {
        try {
            final String STORE_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Store.fxml";

            URL fxmlUrl = getClass().getResource(STORE_FXML_FILE_PATH);
            if (fxmlUrl == null) {
                Path path = Paths.get("src", "hust", "soict", "hedspi", "aims", "screen", "customer", "view", "Store.fxml");
                fxmlUrl = path.toUri().toURL();
            }

            FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
            ViewStoreController viewStoreController = new ViewStoreController(store, cart);
            fxmlLoader.setController(viewStoreController);
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Store");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showFilteredMedia(String filterString) {
        if (filteredList == null) return;

        if (filterString == null || filterString.isEmpty()) {
            filteredList.setPredicate(p -> true);
            return;
        }

        final String lowerCaseFilter = filterString.toLowerCase();

        Predicate<Media> predicate;
        if (radioBtnFilterTitle != null && radioBtnFilterTitle.isSelected()) {
            predicate = media -> media.getTitle() != null && media.getTitle().toLowerCase().contains(lowerCaseFilter);
        } else {
            // default: filter by id if radioBtnFilterId is selected or nothing is selected
            predicate = media -> String.valueOf(media.getId()).contains(lowerCaseFilter);
        }

        filteredList.setPredicate(predicate);
    }
}
