package ie.tus.roombooking;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private List<Booking> bookings = new ArrayList<>();
    private int nextId = 1;

    public Booking createBooking(User user, Room room, TimeSlot slot) {
    	if (!slot.isValid()) {
            throw new IllegalArgumentException("End time must be after start time.");
        }
        if (!room.isAvailable(slot)) {
            throw new IllegalStateException("Room " + room.getRoomName() + " is already booked for this time.");
        }
        
        Booking booking = new Booking(nextId, user, room, slot);
        nextId++;
        bookings.add(booking);
        room.addBookedSlot(slot);
        return booking;
    }
    
    public boolean cancelBooking(User user, int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getId() == bookingId
                    && booking.getUser().getUsername().equals(user.getUsername())) {
                bookings.remove(booking);
                booking.getRoom().removeBookedSlot(booking.getSlot());
                return true;
            }
        }
        return false;
    }

    public List<Booking> getBookingsFor(User user) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getUser().getUsername().equals(user.getUsername())) {
                result.add(booking);
            }
        }
        result.sort(Comparator.comparing((Booking b) -> b.getSlot().getDate())
                .thenComparingInt(b -> b.getSlot().getStartHour()));
        return result;
    }
}