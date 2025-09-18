public class Movie {
    // Atribut
    private int ID;
    private String title;
    private String director;
    private String genre;
    private int duration;
    private double price;

    // Constructor
    public Movie(int ID, String title, String director, String genre, int duration, double price) {
        this.ID = ID;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.duration = duration;
        this.price = price;
    }

    // Method display
    public void display() {
        System.out.println("ID       : " + ID);
        System.out.println("Title    : " + title);
        System.out.println("Director : " + director);
        System.out.println("Genre    : " + genre);
        System.out.println("Duration : " + duration + " minutes");
        System.out.println("Price: " + price);
        System.out.println("----------------------------------");
    }

    // Getter & Setter (opsional)
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
    this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    
}
