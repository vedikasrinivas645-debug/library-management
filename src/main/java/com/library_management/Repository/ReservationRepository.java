
package com.library_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.library_management.entity.Reservation;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {
}
