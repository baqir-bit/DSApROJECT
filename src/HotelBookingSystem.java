import java.util.HashMap;
import java.util.Map;

public class HotelBookingSystem {

    // HashMap to store: Key = Room Number, Value = Guest Name (null means empty)
    private Map<Integer, String> rooms = new HashMap<>();

    // Constructor: Let's prepopulate the hotel with some standard rooms
    public HotelBookingSystem() {
        rooms.put(101, null);
        rooms.put(102, null);
        rooms.put(103, null);
        rooms.put(201, null);
        rooms.put(202, null);
    }

    // 1. Book a Room
    public void bookRoom(int roomNumber, String guestName) {

        if (!rooms.containsKey(roomNumber)) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }


        if (rooms.get(roomNumber) != null) {
            System.out.println("Sorry, Room " + roomNumber + " is already occupied by " + rooms.get(roomNumber) + ".");
        } else {
            rooms.put(roomNumber, guestName);
            System.out.println("Successfully booked Room " + roomNumber + " for " + guestName + ".");
        }
    }


    public void cancelBooking(int roomNumber) {
        if (!rooms.containsKey(roomNumber)) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }

        if (rooms.get(roomNumber) == null) {
            System.out.println("Room " + roomNumber + " is already vacant.");
        } else {
            String guestName = rooms.get(roomNumber);
            rooms.put(roomNumber, null);
            System.out.println("Cancelled booking for " + guestName + ". Room " + roomNumber + " is now available.");
        }
    }


    public void checkAvailability() {
        System.out.println("\n--- AVAILABLE ROOMS ---");
        boolean hasAvailable = false;

        for (int roomNumber : rooms.keySet()) {
            if (rooms.get(roomNumber) == null) {
                System.out.println("Room " + roomNumber + " is available.");
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("No rooms available. The hotel is fully booked!");
        }
    }


    public void viewGuestList() {
        System.out.println("\n--- HOTEL ROOM STATUS LIST ---");
        for (Map.Entry<Integer, String> entry : rooms.entrySet()) {
            int room = entry.getKey();
            String guest = entry.getValue();

            if (guest == null) {
                System.out.println("Room " + room + ": Vacant");
            } else {
                System.out.println("Room " + room + ": " + guest);
            }
        }
    }

    // 5. Search Guest
    public void searchGuest(String guestName) {
        System.out.println("\nSearching for guest: " + guestName);
        boolean found = false;

        for (int roomNumber : rooms.keySet()) {
            String currentGuest = rooms.get(roomNumber);


            if (currentGuest != null && currentGuest.equalsIgnoreCase(guestName)) {
                System.out.println("Found! " + guestName + " is staying in Room " + roomNumber + ".");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Guest '" + guestName + "' is not registered in this hotel.");
        }
    }

}