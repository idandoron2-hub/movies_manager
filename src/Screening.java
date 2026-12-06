public class Screening {
    public static final int DEFAULT_CAPACITY = 10;
    private static int nextId = 1;

    private final int id;
    private Movie movie;
    private String startTime;
    private Seat[] seats;

    public Screening(Movie movie, String startTime) {
        this(movie, startTime, DEFAULT_CAPACITY);
    }

    public Screening(Movie movie, String startTime, int capacity) {
        this.id = nextId++;
        this.movie = movie;
        this.startTime = startTime;

        if (capacity <= 0) {
            capacity = DEFAULT_CAPACITY;
        }
        this.seats = new Seat[capacity];
        for (int i = 0; i < seats.length; i++) {
            seats[i] = new Seat(i + 1);
        }
    }

    public int getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getStartTime() {
        return startTime;
    }


    private Seat findSeat(int number) {
        if (number < 1 || number > seats.length) {
            return null;
        }
        return seats[number - 1];
    }

    public boolean reserveSeat(int number) {
        Seat seat = findSeat(number);
        if (seat == null) {
            return false;
        }
        return seat.reserve();
    }

    public boolean cancelReservation(int number) {
        Seat seat = findSeat(number);
        if (seat == null) {
            return false;
        }
        return seat.cancelReservation();
    }

    public int getAvailableSeats() {
        int count = 0;
        for (Seat seat : seats) {
            if (!seat.isReserved()) {
                count++;
            }
        }
        return count;
    }

    public boolean isFull() {
        return getAvailableSeats() == 0;
    }

    public void printSeats() {
        for (Seat seat : seats) {
            String status = seat.isReserved() ? "reserved" : "not reserved";
            System.out.println("seat  " + seat.getNumber() + ": " + status);
        }
    }

    @Override
    public String toString() {
        return "Screening #" + id + ": " + movie.getTitle() + " at " + startTime
                + ", available seats: " + getAvailableSeats() + "/" + seats.length;
    }
}