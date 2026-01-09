package com.pravin.airlinebookingcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingmodel.FlightBookingModel;
import com.pravin.airlinebookingservice.FlightBookingService;

@Controller
public class FlightBookingController {
	@Autowired
	public FlightBookingService  flightbookingservice ;
	
	@GetMapping("/bookflight")
	public String flightBooking() {
	return "bookflight";	
	}
	@PostMapping("/book")
	public String bookFlight(@ModelAttribute FlightBookingModel flightbookingmodel) {
		String flightcode=flightbookingmodel.getFlightcode();
		String journaydate=flightbookingmodel.getJourneydate();
		long count =flightbookingservice.getcountbydate(flightcode,journaydate);
		System.out.println(count);
		if(count < flightbookingservice.maxpassenger) {
			flightbookingservice.bookFlight(flightbookingmodel);	
			return "redirect:/bookflight";
		}else {
		return "full";
	}

	}
	@GetMapping("/flightdata")
	public String gethistory() {
		return "history";
	}
	
	@PostMapping(value = "/getdata/{journaydate}/{flightcode}")
	public String getjourany(@RequestParam("journaydate")String journaydate,@RequestParam("flightcode")String flightcode , ModelMap modelmap) {
		System.out.println(journaydate);
		System.out.println(flightcode);
		List<FlightBookingEntity> user =flightbookingservice.getrecord(journaydate,flightcode);
		modelmap.addAttribute("allh",user);
		modelmap.addAttribute("title","Flight Booking Details on"+" "+journaydate);
		return "all";		
	}	
	
	
	
}
