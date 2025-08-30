import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BookMyShowMain {
    public static void main(String[] args) {
        System.out.println("Design a Book My Show System");

        BookMyShowService bookMyShowService = BookMyShowService.getInstance();
        // add users
        User ram = new User("1", "Ram", "ram@gmail.com");
        bookMyShowService.addUser(ram);

        // add cities
        City chennai = new City("Chennai");
        City bangalore = new City("Bangalore");
        bookMyShowService.addCities(chennai);
        bookMyShowService.addCities(bangalore);

        // add movies
        Movie retro = new Movie("1", "Retro", "Tamil");
        Movie leo = new Movie("2", "Leo", "Tamil");
        bookMyShowService.addMovies(retro);
        bookMyShowService.addMovies(leo);

        // add theaters
        Theater skyWalk = new Theater("1", "Sky Walk", "Tambaram", chennai);
        Theater rohini = new Theater("2", "Rohini", "Koyambedu", bangalore);
        bookMyShowService.addTheater(skyWalk);
        bookMyShowService.addTheater(rohini);

        // add Shows in the theater
        Show show1 = new Show("1", retro, skyWalk, "2025-08-22");
        Show show2 = new Show("2", retro, skyWalk, "2025-08-23");
        bookMyShowService.addShow(show1);
        bookMyShowService.addShow(show2);

        // Book the Show
        List<String> seats = new ArrayList<>();
        seats.add("A1");
        seats.add("A2");
        bookMyShowService.addBooking(ram, show1, seats);

        // Print Bookings
        Map<String, Booking> bookings = bookMyShowService.getBookings();
        for (String booking : bookings.keySet()) {
            Booking book = bookings.get(booking);
            User user = book.getUser();
            Show show = book.getShow();
            System.out.println("User : " + user.getName() + " has booked show of " + show.getStart() + " in the movie " + show.getMovie().getName());
            System.out.println("Total cost : " + book.getTotalPrices());
        }
    }
}