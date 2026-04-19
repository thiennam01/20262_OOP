package hust.soict.dsai.aims.disc;

public class DigitalVideoDisc {
    private String title;
    private String category;
    private String director;
    private int length;
    private float cost;

    private static int nbDigitalVideoDiscs = 0; // Biến này để đếm tổng số đĩa
    private int id; // Biến này là số thứ tự riêng của mỗi đĩa
    // Constructor 1: title
    public DigitalVideoDisc(String title) {
        this.title = title;
        nbDigitalVideoDiscs++; // Cứ tạo 1 đĩa là máy đếm nhảy thêm 1 số
        this.id = nbDigitalVideoDiscs; // Gán cái số đó vào ID của đĩa
    }

    // Constructor 2: category, title, cost
    public DigitalVideoDisc(String category, String title, float cost) {
        this.category = category;
        this.title = title;
        this.cost = cost;
        nbDigitalVideoDiscs++; // Cứ tạo 1 đĩa là máy đếm nhảy thêm 1 số
        this.id = nbDigitalVideoDiscs; // Gán cái số đó vào ID của đĩa
    }

    // Constructor 3: director, category, title, cost
    public DigitalVideoDisc(String director, String category, String title, float cost) {
        this.director = director;
        this.category = category;
        this.title = title;
        this.cost = cost;
        nbDigitalVideoDiscs++; // Cứ tạo 1 đĩa là máy đếm nhảy thêm 1 số
        this.id = nbDigitalVideoDiscs; // Gán cái số đó vào ID của đĩa
    }

    // Constructor 4: full
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        this.title = title;
        this.category = category;
        this.director = director;
        this.length = length;
        this.cost = cost;
        nbDigitalVideoDiscs++; // Cứ tạo 1 đĩa là máy đếm nhảy thêm 1 số
        this.id = nbDigitalVideoDiscs; // Gán cái số đó vào ID của đĩa
    }

    // Getters (chỉ getter, không setter)
    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDirector() {
        return director;
    }

    public int getLength() {
        return length;
    }

    public float getCost() {
        return cost;
    }
    public int getId() { return id; }
}
