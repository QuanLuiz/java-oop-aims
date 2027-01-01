package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {

    public DigitalVideoDisc(String title) {
        super(title, null, null, 0, 0.0f);
    }
    
    public DigitalVideoDisc(String category, String title, float cost) {
        super(title, category, null, 0, cost);
    }
    
    public DigitalVideoDisc(String director, String category, String title, float cost) {
        super(title, category, director, 0, cost);
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, director, length, cost);
    }

    public boolean isMatch(String title) {
        return this.getTitle().toLowerCase().contains(title.toLowerCase());
    }
    
    public void play() {
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }

    public String toString() {
        return "DVD - " + this.getTitle() + " - " + this.getCategory() + " - " 
               + this.getDirector() + " - " + this.getLength() + " mins: " + this.getCost() + " $";
    }
}