package com.pravin.airlinebookingservice;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pravin.airlinebookingentity.AirlineBookingEntity;
import com.pravin.airlinebookingmodel.AirlineBookingModel;
import com.pravin.airlinebookingrepo.AirlineBookingRepo;


@Service
public class AirlineBookingService {
	@Autowired
	public AirlineBookingRepo airlinebookingrepo;

	public void addFlightToDb(AirlineBookingModel airlinebookingmodel) {
		AirlineBookingEntity entity=new AirlineBookingEntity();
		entity.setSn(airlinebookingmodel.getSn());
		entity.setSource(airlinebookingmodel.getSource());
		entity.setDestination(airlinebookingmodel.getDestination());
		entity.setFlightCode(airlinebookingmodel.getFlightCode());
		entity.setFlightName(airlinebookingmodel.getFlightName());
		entity.setPrice(airlinebookingmodel.getPrice());
		entity.setJourneyTime(airlinebookingmodel.getJourneyTime());
		airlinebookingrepo.save(entity);
		
	}
	public List<AirlineBookingEntity> showAllFlights() {
		return airlinebookingrepo.findAll();
	}

}
