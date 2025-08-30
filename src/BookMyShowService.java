import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookMyShowService {
    private static BookMyShowService instance;
    private final List<City> cities;
    private final Map<String, Movie> movies;
    private final Map<String, Theater> theaters;
    private final Map<String, Show> shows;
    private final Map<String, User> users;
    private final Map<String, Booking> bookings;
    private int bookingID = 0;

    private BookMyShowService() {
        cities = new ArrayList<>();
        movies = new HashMap<>();
        theaters = new HashMap<>();
        shows = new HashMap<>();
        users = new HashMap<>();
        bookings = new HashMap<>();
    }

    public static BookMyShowService getInstance() {
        if (instance == null) {
            instance = new BookMyShowService();
        }
        return instance;
    }

    public void addMovies(Movie movie) {
        movies.put(movie.getId(), movie);
    }

    public void addCities(City city) {
        cities.add(city);
    }

    public void addTheater(Theater theater) {
        theaters.put(theater.getId(), theater);
    }

    public void addShow(Show show) {
        shows.put(show.getId(), show);
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public void addBooking(User user, Show show, List<String> seatIds) {
        List<Seat> bookingSeats = new ArrayList<>();
        for (String seatId : seatIds) {
            Seat seat = show.getSeats().get(seatId);
            if (seat == null || seat.getStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Seat not available: " + seatId);
            }
            seat.setStatus(SeatStatus.BOOKED);
            bookingSeats.add(seat);
        }
        String id = "B" + ++bookingID;
        Booking booking = new Booking(id, user, show, bookingSeats);
        booking.setStatus(BookingStatus.BOOKED);
        bookings.put(booking.getId(), booking);
        user.addBooking(booking);  // update user history
    }

    public List<City> getCities() {
        return cities;
    }

    public Map<String, Movie> getMovies() {
        return movies;
    }

    public Map<String, Theater> getTheaters() {
        return theaters;
    }

    public Map<String, Show> getShows() {
        return shows;
    }

    public Map<String, User> getUsers() {
        return users;
    }

    public Map<String, Booking> getBookings() {
        return bookings;
    }
}
