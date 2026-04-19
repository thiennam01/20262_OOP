package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Aims {
    public static void main(String[] args) {
        // Tạo một giỏ hàng mới
        Cart anOrder = new Cart();

        // Tạo các đĩa DVD mới
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Sci-fi", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);

        // Test thử hàm nạp chồng (overloading) thêm 2 đĩa cùng lúc
        anOrder.addDigitalVideoDisc(dvd1, dvd2);
        
        // Thêm đĩa thứ 3
        anOrder.addDigitalVideoDisc(dvd3);

        // In tổng tiền xem có đúng không
        System.out.println("Tổng tiền là: " + anOrder.totalCost());
        
        // KIỂM TRA ID (Cái này quan trọng nhất Lab 03)
        System.out.println("ID của đĩa 1: " + dvd1.getId());
        System.out.println("ID của đĩa 2: " + dvd2.getId());
        System.out.println("ID của đĩa 3: " + dvd3.getId());
    }
}