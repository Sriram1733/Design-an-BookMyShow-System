import java.util.ArrayList;
import java.util.List;

public class Theater {
    private final String id;
    private final String name;
    private final String location;
    private final List<Show> shows;
    private final City city;

    public Theater(String id, String name, String location, City city) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.city = city;
        shows = new ArrayList<>();
    }

    public void addShows(Show show) {
        shows.add(show);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public City getCity() {
        return city;
    }

    public List<Show> getShows() {
        return shows;
    }
}
