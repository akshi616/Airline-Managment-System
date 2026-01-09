package com.pravin.airlinebookingcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.pravin.airlinebookingentity.AirlineBookingEntity;
import com.pravin.airlinebookingmodel.AirlineBookingModel;
import com.pravin.airlinebookingservice.AirlineBookingService;

@Controller
public class AirlineBookingController {
	@Autowired
	public AirlineBookingService airlinebookingservice;
	@GetMapping("/")
	public String homePage() {
		return "homepage";
	}
	
	@GetMapping("/homepageback")
	public String HomepageBack()
	{
		return "homepage";
	}
	
	@GetMapping("/flightbooking")
	public String addFlight() {
		return "flightbooking";
	}
	
	@PostMapping("/addflight")
	public String addFlightToDb(@ModelAttribute AirlineBookingModel airlinebookingmodel) {
		System.out.println(airlinebookingmodel.getSource());
		airlinebookingservice.addFlightToDb(airlinebookingmodel);
		return "redirect:/";	
	}
	
	@GetMapping(value = "/allflight")
	public String getHomePage(ModelMap modelmap) {
		modelmap.addAttribute("enquiry",new AirlineBookingEntity());
		modelmap.addAttribute("allh",airlinebookingservice.showAllFlights());
		modelmap.addAttribute("title","Welcome to Jet Airways ");
        return "AllFlights";		
	}	
	

}
