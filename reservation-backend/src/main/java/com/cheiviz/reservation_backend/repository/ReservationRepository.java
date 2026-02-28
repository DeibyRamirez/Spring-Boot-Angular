package com.cheiviz.reservation_backend.repository;

import com.cheiviz.reservation_backend.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    boolean existsByDateAndTime(LocalDate date, LocalTime time);
}
