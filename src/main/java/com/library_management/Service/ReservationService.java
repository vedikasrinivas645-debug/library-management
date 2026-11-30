
package com.library_management.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.library_management.Repository.ReservationRepository;
import com.library_management.entity.Reservation;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // Get all reservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Get reservation by ID
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Reservation not found"));
    }

    // Add reservation
    public Reservation addReservation(Reservation reservation) {
        validateReservation(reservation);

        reservation.setStatus("Pending");

        return reservationRepository.save(reservation);
    }

    // Update reservation
    public Reservation updateReservation(Long id, Reservation reservation) {

        Reservation existing = getReservationById(id);

        if (!"Pending".equals(existing.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending reservations can be edited");
        }

        validateReservation(reservation);

        existing.setMemberName(reservation.getMemberName());
        existing.setBookTitle(reservation.getBookTitle());
        existing.setReservationDate(reservation.getReservationDate());

        return reservationRepository.save(existing);
    }

    // Fulfill reservation
    public Reservation fulfillReservation(Long id) {

        Reservation reservation = getReservationById(id);

        if (!"Pending".equals(reservation.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending reservations can be fulfilled");
        }

        reservation.setStatus("Fulfilled");

        return reservationRepository.save(reservation);
    }

    // Cancel reservation
    public Reservation cancelReservation(Long id) {

        Reservation reservation = getReservationById(id);

        if (!"Pending".equals(reservation.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending reservations can be cancelled");
        }

        reservation.setStatus("Cancelled");

        return reservationRepository.save(reservation);
    }

    // Delete reservation
    public void deleteReservation(Long id) {
        Reservation reservation = getReservationById(id);
        reservationRepository.delete(reservation);
    }

    // Validate reservation
    private void validateReservation(Reservation reservation) {

        if (reservation.getMemberName() == null
                || reservation.getMemberName().isBlank()
                || reservation.getBookTitle() == null
                || reservation.getBookTitle().isBlank()
                || reservation.getReservationDate() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Please fill in all reservation fields");
        }
    }
}
