package hust.soict.dsai.aims;

import java.util.Scanner;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;

public class Aims {

    private static Store store = new Store();

    private static Cart cart = new Cart();

    public static void main(String[] args) {

        initialData();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            showMenu();

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    store.print();
                    break;

                case 2:
                    updateStore(sc);
                    break;

                case 3:
                    cartMenu(sc);
                    break;

                case 0:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }

    public static void showMenu() {

        System.out.println("AIMS:");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
    }

    public static void initialData() {

        Book book =
                new Book(
                        1,
                        "Java",
                        "Programming",
                        20f
                );

        DigitalVideoDisc dvd =
                new DigitalVideoDisc(
                        2,
                        "Batman",
                        "Action",
                        25f,
                        120,
                        "Nolan"
                );

        CompactDisc cd =
                new CompactDisc(
                        3,
                        "Album",
                        "Music",
                        30f,
                        0,
                        "ABC",
                        "Taylor"
                );

        cd.addTrack(new Track("Track 1", 5));

        cd.addTrack(new Track("Track 2", 4));

        store.addMedia(book);

        store.addMedia(dvd);

        store.addMedia(cd);
    }

    public static void updateStore(Scanner sc) {

        System.out.println("Enter media title:");

        sc.nextLine();

        String title = sc.nextLine();

        Media media = store.searchByTitle(title);

        if (media != null) {

            store.removeMedia(media);

        } else {

            System.out.println("Media not found");
        }
    }

    public static void cartMenu(Scanner sc) {

        int option;

        do {

            System.out.println("CART MENU");
            System.out.println("1. Show cart");
            System.out.println("2. Sort by title");
            System.out.println("3. Sort by cost");
            System.out.println("0. Back");

            option = sc.nextInt();

            switch (option) {

                case 1:
                    cart.print();
                    break;

                case 2:
                    cart.sortByTitle();
                    break;

                case 3:
                    cart.sortByCost();
                    break;
            }

        } while (option != 0);
    }
}