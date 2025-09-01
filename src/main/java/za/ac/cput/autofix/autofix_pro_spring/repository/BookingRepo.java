package za.ac.cput.autofix.autofix_pro_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.autofix.autofix_pro_spring.domain.Booking;

@Repository
public interface BookingRepo extends JpaRepository<Booking,Long> {
}
