package com.pravin.airlinebookingservice;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;
import com.pravin.airlinebookingmodel.FlightBookingModel;
import com.pravin.airlinebookingrepo.FlightBookingRepo;

@Service
public class FlightBookingService {
	@Autowired
	public FlightBookingRepo flightbookingrepo;
	public Integer maxpassenger=3;
	/*
	public long getcountbydate(String flightcode,String journaydate) {
		long count = flightbookingrepo.countByJourneydateAndFlightcode(flightcode, journaydate);
		return count;
	}
	*/
	public void bookFlight(FlightBookingModel flightbookingmodel) {
		 Random random = new Random(); 
    	 Integer  otp =random.nextInt(10000);
    	 String ot = String.valueOf(otp);
		String ticketid=flightbookingmodel.getName()+""+ot;
		FlightBookingEntity fbe=new FlightBookingEntity();
		fbe.setName(flightbookingmodel.getName());
		fbe.setJourneydate(flightbookingmodel.getJourneydate());
		fbe.setFlightcode(flightbookingmodel.getFlightcode());
		fbe.setFlightclass(flightbookingmodel.getFlightclass());
		fbe.setTicketid(ticketid);
		flightbookingrepo.save(fbe);
		
	}
	public long getcountbydate(String flightcode, String journaydate) {
		long count = flightbookingrepo.countByFlightcodeAndJourneydate(flightcode, journaydate);
		return count;
	}
	public List<FlightBookingEntity> getrecord(String journaydate, String flightcode) {
		List<FlightBookingEntity> u1= flightbookingrepo.findByJourneydateAndFlightcode( journaydate,flightcode);
		System.out.println(u1);
		return u1;	
	}
	public void deletebyid(String ticketid) {
		FlightCancelledEntity  fce=new FlightCancelledEntity ();
		flightbookingrepo.deleteByTicketid(ticketid);
	
		
	}
	public FlightBookingEntity getPassengerByTicketid(String ticketid) {
		
		return flightbookingrepo.findByTicketid(ticketid);
	}
	
	

	

}
