public class Booking {
    private int bookingId;
    private Customer customer;
    private Room room;
    private int nights;

    public Booking(int bookingId, Customer customer, Room room, int nights) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.nights = nights;
    }

    public int getBookingId() { return bookingId; }
    public Room getRoom(){
        return room;
    }

    public double calculateCost() {
        return room.getPrice() * nights;
    }
    
    public Customer getCustomer(){
        return customer;
    }
    @Override
    public String toString() {
        return "Booking " + bookingId + ": " + customer.getName() +
               " -> Room " + room.getRoomId() +
               " for " + nights + " nights";
    }
}
