package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.List; // Phải import List 

public class Book extends Media {
    // Khai báo là List thay vì ArrayList 
    private List<String> authors = new ArrayList<String>(); 

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }
    public Book(String title, String category, float cost) {
        // Gọi thẳng constructor có tham số của Media (truyền id mặc định là 0 hoặc tự tăng)
        super(0, title, category, cost); 
    }
    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
            System.out.println("Author added");
        } else {
            System.out.println("Author already exists");
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println("Author removed");
        } else {
            System.out.println("Author not found");
        }
    }
    
    @Override
    public String toString() {
        // Đề yêu cầu hiển thị cả author list và thông tin khác [cite: 49, 50]
        return "Book: " + getTitle() 
                + " - Category: " + getCategory() 
                + " - Cost: " + getCost() 
                + " - Authors: " + authors.toString();
    }
}