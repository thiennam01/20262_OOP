package hust.soict.dsai.aims.cart;

import java.util.ArrayList;
import java.util.Collections;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.MediaComparatorByCostTitle;
import hust.soict.dsai.aims.media.MediaComparatorByTitleCost;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {

	private ObservableList<Media> itemsOrdered;

    public void addMedia(Media media) {

        if (!itemsOrdered.contains(media)) {

            itemsOrdered.add(media);

            System.out.println("Media added to cart");
        } else {

            System.out.println("Media already exists");
        }
    }

    public void removeMedia(Media media) {

        if (itemsOrdered.remove(media)) {

            System.out.println("Media removed");
        } else {

            System.out.println("Media not found");
        }
    }

    public float totalCost() {

        float total = 0;

        for (Media media : itemsOrdered) {
            total += media.getCost();
        }

        return total;
    }

    public void print() {

        System.out.println("******** CART ********");

        for (Media media : itemsOrdered) {
            System.out.println(media.toString());
        }

        System.out.println("----------------------");

        System.out.println("Total cost: "
                + totalCost());

        System.out.println("************************");
    }

    public void sortByTitle() {

        Collections.sort(
                itemsOrdered,
                new MediaComparatorByTitleCost()
        );
    }

    public void sortByCost() {

        Collections.sort(
                itemsOrdered,
                new MediaComparatorByCostTitle()
        );
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}