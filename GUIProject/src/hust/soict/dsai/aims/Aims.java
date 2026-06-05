package hust.soict.dsai.aims;

import java.util.Scanner;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

public class Aims {

    private static Store store = new Store();

    private static Cart cart = new Cart();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initializeStore();

        int choice;

        do {

            showMenu();

            choice = getIntInput();

            switch (choice) {

                case 1:
                    viewStore();
                    break;

                case 2:
                    updateStore();
                    break;

                case 3:
                    seeCurrentCart();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // ================= MAIN MENU =================

    public static void showMenu() {

        System.out.println("\nAIMS:");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: ");
    }

    // ================= STORE =================

    public static void viewStore() {

        int choice;

        do {

            store.print();

            storeMenu();

            choice = getIntInput();

            switch (choice) {

                case 1:
                    seeMediaDetails();
                    break;

                case 2:
                    addMediaToCart();
                    break;

                case 3:
                    playMedia();
                    break;

                case 4:
                    seeCurrentCart();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    public static void storeMenu() {

        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. See a media’s details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose: ");
    }

    // ================= MEDIA DETAILS =================

    public static void seeMediaDetails() {

        System.out.print("Enter media title: ");

        sc.nextLine();

        String title = sc.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {

            System.out.println("Media not found!");

            return;
        }

        System.out.println(media);

        mediaDetailsMenu();

        int choice = getIntInput();

        switch (choice) {

            case 1:

                cart.addMedia(media);

                break;

            case 2:

                if (media instanceof Playable) {

                    ((Playable) media).play();

                } else {

                    System.out.println("This media cannot be played!");
                }

                break;

            case 0:
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void mediaDetailsMenu() {

        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose: ");
    }

    // ================= ADD MEDIA =================

    public static void addMediaToCart() {

        System.out.print("Enter media title: ");

        sc.nextLine();

        String title = sc.nextLine();

        Media media = store.searchByTitle(title);

        if (media != null) {

            cart.addMedia(media);

        } else {

            System.out.println("Media not found!");
        }
    }

    // ================= PLAY MEDIA =================

    public static void playMedia() {

        System.out.print("Enter media title: ");

        sc.nextLine();

        String title = sc.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {

            System.out.println("Media not found!");

            return;
        }

        if (media instanceof Playable) {

            ((Playable) media).play();

        } else {

            System.out.println("This media cannot be played!");
        }
    }

    // ================= UPDATE STORE =================

    public static void updateStore() {

        System.out.println("\n1. Add media");
        System.out.println("2. Remove media");

        int choice = getIntInput();

        sc.nextLine();

        System.out.print("Enter title: ");

        String title = sc.nextLine();

        Media media = store.searchByTitle(title);

        switch (choice) {

            case 1:

                if (media != null) {

                    System.out.println("Media already exists!");

                } else {

                    Book newBook =
                            new Book(
                                    100,
                                    title,
                                    "Unknown",
                                    10f
                            );

                    store.addMedia(newBook);
                }

                break;

            case 2:

                if (media != null) {

                    store.removeMedia(media);

                } else {

                    System.out.println("Media not found!");
                }

                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // ================= CART =================

    public static void seeCurrentCart() {

        int choice;

        do {

            cart.print();

            cartMenu();

            choice = getIntInput();

            switch (choice) {

                case 1:
                    filterMediaInCart();
                    break;

                case 2:
                    sortMediaInCart();
                    break;

                case 3:
                    removeMediaFromCart();
                    break;

                case 4:
                    playMediaInCart();
                    break;

                case 5:
                    placeOrder();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    public static void cartMenu() {

        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose: ");
    }

    // ================= FILTER =================

    public static void filterMediaInCart() {

        System.out.println("1. Filter by title");

        int choice = getIntInput();

        if (choice == 1) {

            sc.nextLine();

            System.out.print("Enter title: ");

            String title = sc.nextLine();

            for (Media media : cart.getItemsOrdered()) {

                if (media.getTitle()
                        .equalsIgnoreCase(title)) {

                    System.out.println(media);
                }
            }
        }
    }

    // ================= SORT =================

    public static void sortMediaInCart() {

        System.out.println("1. Sort by title");
        System.out.println("2. Sort by cost");

        int choice = getIntInput();

        switch (choice) {

            case 1:

                cart.sortByTitle();

                break;

            case 2:

                cart.sortByCost();

                break;

            default:

                System.out.println("Invalid choice!");
        }

        cart.print();
    }

    // ================= REMOVE =================

    public static void removeMediaFromCart() {

        sc.nextLine();

        System.out.print("Enter title: ");

        String title = sc.nextLine();

        Media found = null;

        for (Media media : cart.getItemsOrdered()) {

            if (media.getTitle()
                    .equalsIgnoreCase(title)) {

                found = media;

                break;
            }
        }

        if (found != null) {

            cart.removeMedia(found);

        } else {

            System.out.println("Media not found!");
        }
    }

    // ================= PLAY IN CART =================

    public static void playMediaInCart() {

        sc.nextLine();

        System.out.print("Enter title: ");

        String title = sc.nextLine();

        for (Media media : cart.getItemsOrdered()) {

            if (media.getTitle()
                    .equalsIgnoreCase(title)) {

                if (media instanceof Playable) {

                    ((Playable) media).play();

                } else {

                    System.out.println("Cannot play this media!");
                }

                return;
            }
        }

        System.out.println("Media not found!");
    }

    // ================= ORDER =================

    public static void placeOrder() {

        cart.getItemsOrdered().clear();

        System.out.println("Order created successfully!");
    }

    // ================= INPUT =================

    public static int getIntInput() {

        while (!sc.hasNextInt()) {

            System.out.println("Please enter a number!");

            sc.next();

        }

        return sc.nextInt();
    }

    // ================= SAMPLE DATA =================

    public static void initializeStore() {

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
}