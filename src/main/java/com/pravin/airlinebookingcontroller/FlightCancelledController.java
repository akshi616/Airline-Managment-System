package com.pravin.airlinebookingcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pravin.airlinebookingentity.FlightBookingEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;
import com.pravin.airlinebookingservice.FlightBookingService;
import com.pravin.airlinebookingservice.FlightCancelledService;

@Controller
public class FlightCancelledController {
	@Autowired
	public FlightCancelledService cancelservice ;
	@Autowired
	public FlightBookingService flightbookingservice;
	
	@GetMapping("/cancel")
	public String cancelticket() {
		return "cancel";
	}
	
	@PostMapping(value = "/cancelticket/{ticketid}")
	public String getjourany(@RequestParam("ticketid")String ticketid , ModelMap modelmap) {
		FlightBookingEntity updateduser=flightbookingservice.getPassengerByTicketid(ticketid);
		cancelservice.cancelledFlight(updateduser);
		System.out.println(ticketid);
		flightbookingservice.deletebyid(ticketid );
		//modelmap.addAttribute("allh",user);
		return "/cancel";		
	}	
	@GetMapping(value = "/canceledticket")
	public String getHomePage(ModelMap modelmap) {
		modelmap.addAttribute("enquiry",new FlightCancelledEntity ());
		modelmap.addAttribute("all",cancelservice.showCanceledticket());
		modelmap.addAttribute("title","Ticket Cancelled Passangers ");
        return "all_Canceled";		
	}	

}
