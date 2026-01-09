package com.pravin.airlinebookingservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;
import com.pravin.airlinebookingrepo.FlightCancelledRepo;

@Service
public class FlightCancelledService {
	@Autowired
	public FlightCancelledRepo flightcancelledrepo;
	
	
	public void cancelledFlight(FlightBookingEntity updatedUser) {
		FlightCancelledEntity fce=new FlightCancelledEntity();
		fce.setName(updatedUser.getName());
		fce.setJourneydate(updatedUser.getJourneydate());
		fce.setFlightcode(updatedUser.getFlightcode());
		fce.setFlightclass(updatedUser.getFlightclass());
		fce.setTicketid(updatedUser.getTicketid());
		flightcancelledrepo.save(fce);
	}


	public List<FlightCancelledEntity> showCanceledticket() {
		
		return flightcancelledrepo.findAll();
	}
	
	
	
	

}
