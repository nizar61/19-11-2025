public class Movie {
// Getters and setters
public int getId() {
return id;
}


public void setId(int id) {
this.id = id;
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


// display method as requested in the diagram
public void display() {
System.out.println("Movie ID : " + id);
System.out.println("Title : " + title);
System.out.println("Director : " + director);
System.out.println("Genre : " + genre);
System.out.println("Duration : " + duration + " minutes");
System.out.println("-------------------------------");
}


@Override
public String toString() {
return "Movie{" +
"id=" + id +
", title='" + title + '\'' +
", director='" + director + '\'' +
", genre='" + genre + '\'' +
", duration=" + duration +
'}';
}
}