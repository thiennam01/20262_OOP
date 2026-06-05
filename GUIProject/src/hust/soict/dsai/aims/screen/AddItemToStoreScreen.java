package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected Cart cart;
    protected JTextField tfTitle, tfCategory, tfCost;
    protected JPanel centerPanel;

    public AddItemToStoreScreen(Store store, Cart cart, String titleWindow) {
        this.store = store;
        this.cart = cart;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        // Thanh MenuBar để quay lại Store hoặc Cart
        cp.add(createMenuBar(), BorderLayout.NORTH);

        // Vùng nhập liệu trung tâm
        centerPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        centerPanel.add(new JLabel("Title:"));
        tfTitle = new JTextField();
        centerPanel.add(tfTitle);

        centerPanel.add(new JLabel("Category:"));
        tfCategory = new JTextField();
        centerPanel.add(tfCategory);

        centerPanel.add(new JLabel("Cost ($):"));
        tfCost = new JTextField();
        centerPanel.add(tfCost);

        // Gọi hàm bổ sung các trường riêng biệt của lớp con (DVD, CD, Book)
        addAdditionalFields();

        JButton btnAdd = new JButton("Add Item");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnSubmitPressed();
            }
        });
        
        cp.add(centerPanel, BorderLayout.CENTER);
        cp.add(btnAdd, BorderLayout.SOUTH);

        setTitle(titleWindow + " - Nguyễn Thiện Nam - 20235790");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    protected abstract void addAdditionalFields();
    protected abstract void btnSubmitPressed();

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem itemStore = new JMenuItem("View Store");
        JMenuItem itemCart = new JMenuItem("View Cart");

        itemStore.addActionListener(e -> {
            new StoreScreen(store, cart);
            this.dispose();
        });

        itemCart.addActionListener(e -> {
            new CartScreen(cart);
            this.dispose();
        });

        menu.add(itemStore);
        menu.add(itemCart);
        menuBar.add(menu);
        return menuBar;
    }
}