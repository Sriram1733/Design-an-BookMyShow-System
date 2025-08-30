import java.util.ArrayList;
import java.util.List;

public class City {
    private final String name;
    private final List<Movie> movies;

    public City(String name) {
        this.name = name;
        movies = new ArrayList<>();
    }

    public void addMovies(Movie movie) {
        movies.add(movie);
    }

    public String getName() {
        return name;
    }

    public List<Movie> getMovies() {
        return movies;
    }
}
