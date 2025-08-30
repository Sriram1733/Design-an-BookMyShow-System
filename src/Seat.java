public class Seat {
    private final String id;
    private final char row;
    private final int col;
    private final SeatType type;
    private SeatStatus status;
    private final double price;

    public Seat(String id, char row, int col, double price, SeatType type) {
        this.id = id;
        this.row = row;
        this.col = col;
        this.price = price;
        this.type = type;
        status = SeatStatus.AVAILABLE;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public SeatType getType() {
        return type;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

}
