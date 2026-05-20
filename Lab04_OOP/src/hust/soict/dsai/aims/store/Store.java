package hust.soict.dsai.aims.store;

import java.util.ArrayList;

import hust.soict.dsai.aims.media.Media;

public class Store {

    private ArrayList<Media> itemsInStore =
            new ArrayList<>();

    public void addMedia(Media media) {

        if (!itemsInStore.contains(media)) {

            itemsInStore.add(media);

            System.out.println("Media added to store");
        } else {

            System.out.println("Media already exists");
        }
    }

    public void removeMedia(Media media) {

        if (itemsInStore.remove(media)) {

            System.out.println("Media removed from store");
        } else {

            System.out.println("Media not found");
        }
    }

    public void print() {

        System.out.println("========= STORE =========");

        for (Media media : itemsInStore) {
            System.out.println(media);
        }

        System.out.println("=========================");
    }

    public Media searchByTitle(String title) {

        for (Media media : itemsInStore) {

            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }

        return null;
    }

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }
}