package com.pravin.airlinebookingrepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;

import jakarta.transaction.Transactional;

public interface FlightBookingRepo extends JpaRepository<FlightBookingEntity, Integer>{

	long countByFlightcodeAndJourneydate(String flightcode, String journaydate);

	List<FlightBookingEntity> findByJourneydateAndFlightcode(String journeydate, String flightcode);

	//List<FlightBookingEntity> deleteByJourneydateAndTicketid(String journeydate, String ticketid);
	@Transactional
	List<FlightBookingEntity> deleteByTicketid(String ticketid);

	FlightBookingEntity findByTicketid(String ticketid);

	
	
	

}
