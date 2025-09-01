package za.ac.cput.autofix.autofix_pro_spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.autofix.autofix_pro_spring.domain.Booking;
import za.ac.cput.autofix.autofix_pro_spring.repository.*;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepo BookingRepo;

    @Autowired
    // Constructor injection is best practice
    public BookingService(BookingRepo BookingRepo) {
        this.BookingRepo = BookingRepo;
    }

    // ✅ CREATE
    public Booking createBooking(Booking booking) {
        return BookingRepo.save(booking);
    }

    // ✅ READ (all)
    public List<Booking> getAllBookings() {
        return BookingRepo.findAll();
    }

    // ✅ READ (by id)
    public Optional<Booking> getBookingById(Long id) {
        return BookingRepo.findById(id);
    }

    // ✅ UPDATE
    public Booking updateBooking(Long id, Booking updatedBooking) {
        return BookingRepo.findById(id)
                .map(existing -> {
                    existing.setCustomerName(updatedBooking.getCustomerName());
                    existing.setEmail(updatedBooking.getEmail());
                    existing.setPhoneNumber(updatedBooking.getPhoneNumber());
                    existing.setCarModel(updatedBooking.getCarModel());
                    existing.setServiceType(updatedBooking.getServiceType());
                    existing.setPreferredDate(updatedBooking.getPreferredDate());
                    existing.setPreferredTime(updatedBooking.getPreferredTime());
                    existing.setDescription(updatedBooking.getDescription());
                    return BookingRepo.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }

    // ✅ DELETE
    public void deleteBooking(Long id) {
        if (!BookingRepo.existsById(id)) {
            throw new RuntimeException("Booking not found with id: " + id);
        }
        BookingRepo.deleteById(id);
    }
}
