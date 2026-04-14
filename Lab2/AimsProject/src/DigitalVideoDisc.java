public class DigitalVideoDisc {
    private String title;
    private String category;
    private String director;
    private int length;
    private float cost;


    private int id;

    private static int nbDigitalVideoDisc = 0;

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        this.title = title;
        this.category = category;
        this.director = director;
        this.length = length;
        this.cost = cost;


        nbDigitalVideoDisc++;
        this.id = nbDigitalVideoDisc;
    }


    public DigitalVideoDisc(String title) {
        this(title, null, null, 0, 0.0f);
    }

    public DigitalVideoDisc(String category, String title, float cost) {
        this(title, category, null, 0, cost);
    }

    public DigitalVideoDisc(String director, String category, String title, float cost) {
        this(title, category, director, 0, cost);
    }


    public int getId() { return id; }
    public static int getNbDigitalVideoDisc() { return nbDigitalVideoDisc; }


    public void setTitle(String title) { this.title = title; }
}