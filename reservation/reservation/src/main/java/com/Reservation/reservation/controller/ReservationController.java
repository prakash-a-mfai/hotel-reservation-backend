package com.Reservation.reservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Reservation.reservation.entity.Reservation;
import com.Reservation.reservation.repository.ReservationRepository;



@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")

public class ReservationController {

	 @Autowired
	 private ReservationRepository reservationRepository;
	
//	readall
	 @GetMapping
	    public List<Reservation> getAllReservations() {
	        return reservationRepository.findAll();
	    }
//	 readone
	 @GetMapping("/{id}")
	    public Reservation getReservation(@PathVariable Long id) {
	        return reservationRepository.findById(id).orElse(null);
	    }
	 
	// create
	    @PostMapping
	    public Reservation addReservation(@RequestBody Reservation reservation) {
	        return reservationRepository.save(reservation);
	    }
	    
//	  Upd
	    @PutMapping("/{id}")
	    public Reservation updateReservation(@PathVariable Long id, @RequestBody Reservation updatedReservation) {
	        updatedReservation.setId(id);
	        return reservationRepository.save(updatedReservation);
	    }
	    
//	delete
	    @DeleteMapping("/{id}")
	    public void deleteReservation(@PathVariable Long id) {
	        reservationRepository.deleteById(id);
	    }
	}
	 

