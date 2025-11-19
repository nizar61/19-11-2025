import java.util.ArrayList;
import java.util.List;


public class MovieTes {
public static void main(String[] args) {
// Create some Movie objects
Movie m1 = new Movie(1, "The Matrix", "Lana Wachowski & Lilly Wachowski", "Sci-Fi", 136);
Movie m2 = new Movie(2, "Inception", "Christopher Nolan", "Sci-Fi/Thriller", 148);
Movie m3 = new Movie(3, "Parasite", "Bong Joon-ho", "Drama/Thriller", 132);


// Display individually
m1.display();
m2.display();
m3.display();


// Put movies in a list and iterate
List<Movie> movies = new ArrayList<>();
movies.add(m1);
movies.add(m2);
movies.add(m3);


System.out.println("Displaying movies from list:\n");
for (Movie m : movies) {
// you can use either display() or toString()
m.display();
}


// Example of updating a field
m3.setDuration(133);
System.out.println("After updating duration of Parasite:");
m3.display();
}
}