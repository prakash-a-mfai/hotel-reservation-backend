package com.Reservation.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Reservation.reservation.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
	

}
