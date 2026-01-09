package com.pravin.airlinebookingrepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;

import jakarta.transaction.Transactional;

public interface FlightCancelledRepo extends JpaRepository<FlightCancelledEntity , Integer>{

	
	
	
	

}
