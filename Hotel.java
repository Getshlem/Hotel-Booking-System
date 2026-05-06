import java.util.*;

public class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private int bookingCounter = 1;

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void removeRoom(int roomId) {
        rooms.removeIf(r -> r.getRoomId() == roomId);
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : rooms) {
            if (r.isAvailable()){
                available.add(r);
        }
        else{
            System.err.println("Room is already taken!");
        }
    }
    return available;
    }
    public Booking bookRoom(Customer customer, int roomId, int nights) {
        for (Room r : rooms) {
            if (r.getRoomId() == roomId && r.isAvailable()) {
                r.setAvailable(false);
                Booking booking = new Booking(bookingCounter++, customer, r, nights);
                bookings.add(booking);
                return booking;
            }
        }
        return null;
    }

    public boolean cancelBooking(int bookingId) {
        Iterator<Booking> it = bookings.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.getBookingId() == bookingId) {
                b.getRoom().setAvailable(true);
                it.remove();
                return true;
            }
        }
        return false;
    }
    public Booking bookRoomByType(Customer customer,String type,int nights){
        for(Room r:rooms){
            if(r.getType().equalsIgnoreCase(type)&&r.isAvailable()){
                r.setAvailable(false);
                Booking booking=new Booking(bookingCounter++, customer, r, nights);
                bookings.add(booking);
                return booking;
            }
        }
        return null;
    }
    public void showBookings(){
        if (bookings.isEmpty()){
            System.out.println("Booking not found!");
            return;
        }
        System.out.println("Current Bookings");
        for(Booking b:bookings){
            System.out.println("Booking ID: "+ b.getBookingId()
        + ", Name: "+ b.getCustomer().getName() + ", Room ID: " +b.getRoom().getRoomId());
        }
        }
    }
