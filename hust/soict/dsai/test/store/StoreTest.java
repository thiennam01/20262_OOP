package hust.soict.dsai.test.store;

import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class StoreTest {
    public static void main(String[] args) {

        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Batman");
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Superman");

        store.addDVD(dvd1);
        store.addDVD(dvd2);

        System.out.println("Added 2 DVDs to store");

        store.removeDVD(dvd1);
        System.out.println("Removed 1 DVD from store");
    }
}