public class Screening {
    private static int nextId = 1;
    public static final int DEFAULT_CAPACITY = 10;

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

        int validCapacity = (capacity > 0) ? capacity : DEFAULT_CAPACITY;
        this.seats = new Seat[validCapacity];
        for (int i = 0; i < validCapacity; i++) {
            this.seats[i] = new Seat(i + 1);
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

    public boolean reserveSeat(int number) {
        if (number < 1 || number > seats.length) {
            return false;
        }
        return seats[number - 1].reserve();
    }

    public boolean cancelReservation(int number) {
        if (number < 1 || number > seats.length) {
            return false;
        }
        return seats[number - 1].cancelReservation();
    }

    public int getAvailableSeats() {
        int available = 0;
        for (int i = 0; i < seats.length; i++) {
            if (!seats[i].isReserved()) {
                available++;
            }
        }
        return available;
    }

    public boolean isFull() {
        return getAvailableSeats() == 0;
    }

    public void printSeats() {
        for (int i = 0; i < seats.length; i++) {
            String status = seats[i].isReserved() ? "תפוס" : "פנוי";
            System.out.println("מקום " + seats[i].getNumber() + ": " + status);
        }
    }

    @Override
    public String toString() {
        return "Screening #" + id +
                " | Movie: " + movie.getTitle() +
                " | Time: " + startTime +
                " | Available: " + getAvailableSeats() + "/" + seats.length;
    }
}