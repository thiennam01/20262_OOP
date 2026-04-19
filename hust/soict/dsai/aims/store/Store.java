package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Store {
    private DigitalVideoDisc itemsInStore[] = new DigitalVideoDisc[100];
    private int qtyInStore = 0;

    public void addDVD(DigitalVideoDisc dvd) {
        itemsInStore[qtyInStore] = dvd;
        qtyInStore++;
        System.out.println("Đã thêm đĩa vào kho!");
    }

    public void removeDVD(DigitalVideoDisc dvd) {
        // Viết code xóa đĩa ở đây, hoặc để sau cũng được
    }
}