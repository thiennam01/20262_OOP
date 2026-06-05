package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {

    public DigitalVideoDisc(
            int id,
            String title,
            String category,
            float cost,
            int length,
            String director) {

        super(id, title, category, cost, length, director);
    }
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        
        super(0, title, category, cost, length, director); 
    }
    @Override
    public void play() {

        if (getLength() <= 0) {
            System.out.println("ERROR: DVD length is non-positive");
            return;
        }

        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }

    @Override
    public String toString() {

        return "DVD - "
                + getTitle()
                + " - "
                + getCategory()
                + " - "
                + getDirector()
                + " - "
                + getLength()
                + ": "
                + getCost()
                + "$";
    }
}