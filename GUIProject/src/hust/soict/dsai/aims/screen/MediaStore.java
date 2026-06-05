package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.cart.Cart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MediaStore extends JPanel {
    private Media media;
    private Cart cart;

    public MediaStore(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // 1. Hiển thị tiêu đề sản phẩm
        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 2. Hiển thị giá sản phẩm
        JLabel cost = new JLabel(String.format("%.2f $", media.getCost()));
        cost.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 3. Khối chứa các nút bấm hành động (Add to cart / Play)
        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        // Cài đặt nút Add to Cart
        JButton btnAddToCart = new JButton("Add to cart");
        container.add(btnAddToCart);
        
        // Xử lý sự kiện thêm sản phẩm vào giỏ hàng thực tế
        btnAddToCart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cart.addMedia(media); // Thêm vào đối tượng cart chung của ứng dụng
                JOptionPane.showMessageDialog(null, 
                        "Successfully added \"" + media.getTitle() + "\" to cart!", 
                        "Cart Update", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Kiểm tra điều kiện hiển thị nút Play (Chỉ dành cho DVD và CD)
        if (media instanceof Playable) {
            JButton btnPlay = new JButton("Play");
            container.add(btnPlay);
            
            // Xử lý sự kiện bật cửa sổ Dialog thông báo đang phát Media
            btnPlay.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JDialog dialog = new JDialog();
                    dialog.setTitle("AIMS Player Simulation");
                    dialog.setSize(350, 150);
                    dialog.setLocationRelativeTo(null); // Giữa màn hình
                    
                    JLabel label = new JLabel("Now playing: " + media.getTitle(), SwingConstants.CENTER);
                    label.setFont(new Font(label.getFont().getName(), Font.BOLD, 14));
                    
                    dialog.add(label);
                    dialog.setModal(true); // Khóa màn hình chính cho đến khi tắt thông báo này
                    dialog.setVisible(true);
                }
            });
        }

        // Sắp xếp các thành phần theo trục dọc
        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        // Tạo đường viền phân cách giữa các ô sản phẩm trên lưới StoreScreen
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}