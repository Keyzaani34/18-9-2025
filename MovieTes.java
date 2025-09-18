public class MovieTes {
    public static void main(String[] args) {
        // Membuat objek Movie
        Movie m1 = new Movie(1, "Attack on Titan final", "Hajime Hisayama", "Dark Fantasy", 145, 60000);
        Movie m2 = new Movie(2, "Suzume", "Makoto Shinkai", "Fantasy", 122, 55000);
        Movie m3 = new Movie(3, "Spirited Away", "Hayao Miyazaki", "Animation", 122, 60000);

        // Menampilkan data movie
        m1.display();
        m2.display();
        m3.display();
    }
}
