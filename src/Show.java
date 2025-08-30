import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Show {
    private final String id;
    private final Movie movie;
    private final Theater theater;
    private final Date start;
    private final Map<String, Seat> seats;

    public Show(String id, Movie movie, Theater theater, String start) {
        this.id = id;
        this.movie = movie;
        this.theater = theater;
        this.start = getDate(start);
        this.seats = new HashMap<>();
        for (int i = 0; i < 20; i++) {
            int col = i + 1;
            Seat showSeat;
            if (i < 10) {
                showSeat = new Seat("A" + col, 'A', col, 120, SeatType.NORMAL);
            } else {
                showSeat = new Seat("B" + col, 'B', col, 200, SeatType.PREMIUM);
            }
            seats.put(showSeat.getId(), showSeat);
        }
    }

    private Date getDate(String date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date formatDate;
        try {
            formatDate = simpleDateFormat.parse(date);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return formatDate;
    }

    public String getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Theater getTheater() {
        return theater;
    }

    public Date getStart() {
        return start;
    }

    public Map<String, Seat> getSeats() {
        return seats;
    }
}

