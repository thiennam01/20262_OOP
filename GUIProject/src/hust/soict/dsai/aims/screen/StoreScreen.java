package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StoreScreen extends JFrame {
    private Store store;
    private Cart cart;

    public StoreScreen(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
        
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Store - Nguyễn Thiện Nam - 20235790");
        setSize(1024, 768);
        setLocationRelativeTo(null); 
        setVisible(true);
    }

    // Tạo vùng phía Bắc bao gồm MenuBar và Header
    private JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    // Tạo thanh MenuBar với đầy đủ các sự kiện chuyển đổi màn hình
    private JMenuBar createMenuBar() {
        JMenuBar menu = new JMenuBar();
        JMenu smOptions = new JMenu("Options");
        
        JMenu smUpdateStore = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        JMenuItem addCD = new JMenuItem("Add CD");
        JMenuItem addDVD = new JMenuItem("Add DVD");
        
        // Sự kiện khi click chọn Add DVD -> Chuyển sang màn hình thêm DVD
        addDVD.addActionListener(e -> {
            new AddDigitalVideoDiscToStoreScreen(store, cart).setVisible(true);
            this.dispose();
        });
        
        // Bạn có thể bổ sung ActionListener tương tự cho Add Book và Add CD nếu đã làm giao diện cho chúng
        smUpdateStore.add(addBook);
        smUpdateStore.add(addCD);
        smUpdateStore.add(addDVD);
        smOptions.add(smUpdateStore);
        
        // Thêm lựa chọn View Store (Chính màn hình này)
        JMenuItem viewStoreItem = new JMenuItem("View store");
        viewStoreItem.addActionListener(e -> {
            // Đang ở StoreScreen rồi nên chỉ cần thông báo hoặc không làm gì
        });
        smOptions.add(viewStoreItem);

        // Thêm lựa chọn View Cart -> Chuyển sang màn hình Giỏ hàng
        JMenuItem viewCartItem = new JMenuItem("View cart");
        viewCartItem.addActionListener(e -> {
            new CartScreen(cart);
            this.dispose();
        });
        smOptions.add(viewCartItem);
        
        menu.add(smOptions);
        return menu;
    }

    // Tạo vùng Header chứa tiêu đề và nút xem giỏ hàng nhanh
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS STORE");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        JButton viewCart = new JButton("View cart");
        viewCart.setPreferredSize(new Dimension(100, 50));
        viewCart.setMaximumSize(new Dimension(100, 50));
        
        // Sự kiện click nút "View Cart" nhanh ở góc phải -> Sang màn hình giỏ hàng FX
        viewCart.addActionListener(e -> {
            new CartScreen(cart);
            this.dispose(); 
        });

        header.add(Box.createRigidArea(new Dimension(10, 0)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(viewCart);
        header.add(Box.createRigidArea(new Dimension(10, 0)));

        return header;
    }

    // Tạo vùng Trung tâm chứa lưới sản phẩm dưới dạng Grid (3 cột)
    private JPanel createCenter() {
        JPanel center = new JPanel();
        ArrayList<Media> mediaInStore = store.getItemsInStore();
        
        // Thiết kế Grid Layout có 3 cột, số hàng tự động tính toán dựa trên số sản phẩm hiện có
        center.setLayout(new GridLayout((mediaInStore.size() + 2) / 3, 3, 10, 10));

        for (Media media : mediaInStore) {
            MediaStore cell = new MediaStore(media, cart);
            center.add(cell);
        }

        return center;
    }

    // Hàm main độc lập để kiểm tra toàn bộ giao diện Store và luồng kết nối
    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();

        // Nạp dữ liệu mẫu vào cửa hàng để test
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new Book("Java Programming", "Technology", 29.99f));
        store.addMedia(new CompactDisc("Thriller", "Pop", "Michael Jackson", 15.5f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Sci-Fi", "George Lucas", 124, 24.95f));
        store.addMedia(new Book("Design Patterns", "Computer Science", 39.5f));

        new StoreScreen(store, cart);
    }
}