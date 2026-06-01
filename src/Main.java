class Main2 {
    public static void main(String[] args) {
        HotelBookingSystem hotel = new HotelBookingSystem();

        hotel.bookRoom(101, "Alice");
        hotel.bookRoom(102, "Bob");
        hotel.bookRoom(101, "Charlie");

        hotel.checkAvailability();

        hotel.viewGuestList();

        hotel.searchGuest("Bob");
        hotel.searchGuest("John");


        hotel.cancelBooking(102);
        hotel.checkAvailability();
    }
}