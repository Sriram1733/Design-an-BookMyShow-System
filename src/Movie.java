import java.util.ArrayList;
import java.util.List;

public class Movie {
    private final String id;
    private final String name;
    private final String language;
    private final List<Theater> theaters;

    public Movie(String id, String name, String language) {
        this.id = id;
        this.name = name;
        this.language = language;
        theaters = new ArrayList<>();
    }

    public void addTheater(Theater theater) {
        theaters.add(theater);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLanguage() {
        return language;
    }

    public List<Theater> getTheaters() {
        return theaters;
    }
}
