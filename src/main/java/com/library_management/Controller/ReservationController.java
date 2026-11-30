
package com.library_management.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library_management.Service.ReservationService;
import com.library_management.entity.Reservation;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Get all reservations
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    // Get reservation by ID
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    // Add reservation
    @PostMapping
    public ResponseEntity<Reservation> addReservation(
            @RequestBody Reservation reservation) {

        Reservation savedReservation =
                reservationService.addReservation(reservation);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedReservation);
    }

    // Update reservation
    @PutMapping("/{id}")
    public Reservation updateReservation(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {

        return reservationService.updateReservation(id, reservation);
    }

    // Fulfill reservation
    @PutMapping("/{id}/fulfill")
    public Reservation fulfillReservation(@PathVariable Long id) {
        return reservationService.fulfillReservation(id);
    }

    // Cancel reservation
    @PutMapping("/{id}/cancel")
    public Reservation cancelReservation(@PathVariable Long id) {
        return reservationService.cancelReservation(id);
    }

    // Delete reservation
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReservation(@PathVariable Long id) {

        reservationService.deleteReservation(id);

        return ResponseEntity.ok("Reservation deleted successfully");
    }
}
