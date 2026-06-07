package hust.soict.hedspi.test.screen.customer.store;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Track;
import hust.soict.hedspi.aims.store.Store;
import hust.soict.hedspi.aims.screen.customer.controller.ViewStoreController;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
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

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        store.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);
        store.addMedia(dvd2);

        Book book1 = new Book(1, "Java Programming", "Education", 29.95f);
        book1.addAuthor("John Doe");
        store.addMedia(book1);

        CompactDisc cd1 = new CompactDisc(1, "Abbey Road", "Rock", 9.99f, "The Beatles", 0, "The Beatles");
        cd1.addTrack(new Track("Come Together", 259));
        cd1.addTrack(new Track("Something", 183));
        store.addMedia(cd1);

        launch(args);
    }
}
