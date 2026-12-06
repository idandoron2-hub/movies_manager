public class Seat {
    private final int number;
    private boolean reserved;

    public Seat(int number) {
        this.number = number;
        this.reserved = false;
    }

    public int getNumber() {
        return number;
    }

    public boolean isReserved() {
        return reserved;
    }

    public boolean reserve() {
        if (reserved) {
            return false;
        }
        reserved = true;
        return true;
    }

    public boolean cancelReservation() {
        if (!reserved) {
            return false;
        }
        reserved = false;
        return true;
    }
}
