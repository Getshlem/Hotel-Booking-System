import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner scanner = new Scanner(System.in);

        
        for(int i=1;i<=50;i++){
        hotel.addRoom(new Room(i, "Single", 500));}
        for(int i=51;i<=80;i++){
        hotel.addRoom(new Room(i, "Double", 1000));}
        for(int i=81;i<=100;i++){
        hotel.addRoom(new Room(i, "Suite", 1500));}

        int choice;

        do {
            System.out.println("\n HOTEL BOOKING SYSTEM ");
            System.out.println(" ");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Add Room");
            System.out.println("5. Remove Room");
            System.out.println("0. Exit");
            System.out.println("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Rooms:");
                    for (Room r : hotel.getAvailableRooms()) {
                        System.out.println(r);
                    }
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    scanner.nextLine(); 
                    String name = scanner.nextLine();

                    System.out.print("Enter Room Type(Single/Double/Suite): ");
                    String type=scanner.nextLine();

                    System.out.print("Enter number of nights: ");
                    int nights = scanner.nextInt();

                    Customer customer = new Customer(1, name);
                    Booking booking = hotel.bookRoomByType(customer, type, nights);

                    if (booking != null) {
                        System.out.println("Booking Successful!");
                        System.out.println("Total Cost: " + booking.calculateCost()+" ETB");
                    } else {
                        System.out.println("No available Rooms of this Type!");
                    }
                    break;

                case 3:
                    hotel.showBookings();
                    System.out.print("Enter Booking ID to cancel: ");
                    int bookingId = scanner.nextInt();

                    if (hotel.cancelBooking(bookingId)) {
                        System.out.println("Booking Cancelled!");
                    }
                    else{
                        System.out.println("Invalid Booking ID!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Room ID: ");
                    int newId = scanner.nextInt();
                    if(newId>100){

                    System.out.print("Enter Room Type(Single/Double/Suite): ");
                    scanner.nextLine();
                    type = scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();

                    hotel.addRoom(new Room(newId, type, price));
                    System.out.println("Room added!");
                    }
                    else{
                        System.out.println("Room is already available!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Room ID to remove: ");
                    int removeId = scanner.nextInt();

                    hotel.removeRoom(removeId);
                    System.out.println("Room removed!");
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }
}
