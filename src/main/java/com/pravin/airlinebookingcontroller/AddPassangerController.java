package com.pravin.airlinebookingcontroller;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pravin.airlinebookingentity.AddPassangerEntity;
import com.pravin.airlinebookingmodel.AddPassangerModel;
import com.pravin.airlinebookingmodel.PassangerLogin;
import com.pravin.airlinebookingservice.AddPassangerService;



@Controller
public class AddPassangerController {
	@Autowired
	public AddPassangerService addpassangerservice;
	
	@GetMapping("/addpassanger")
	public String addPassanger() {
		return "addpassanger";
		}
	@PostMapping("/adddetails")
	public String addPassangerToDb(@ModelAttribute AddPassangerModel  addpassangermodel ) {
		
		addpassangerservice.addPassangerToDb(addpassangermodel);
		return "redirect:/";	
	}
	
	@GetMapping("/loginpage")
	public String  homePage1() {
		return "login";
	}
	
	@PostMapping("/checkvaliduser")
	public String  userlogin(@ModelAttribute PassangerLogin passangerlogin) {
		
		AddPassangerModel userdata = addpassangerservice.userlogin(passangerlogin);
		if(userdata !=null) {	
		
			return "redirect:/bookflight";	
		}else
			
		return "redirect:/lns";
	}
	
	@GetMapping("/edit")
	public String homeEdit() {
	return "Edit";
	}
	
	@PostMapping("/update/{email}") 
	public String updateUser(@RequestParam("email") String email ,ModelMap modelmap) { 
		AddPassangerEntity updatedUser = addpassangerservice.getUserByEmail(email);
		modelmap.addAttribute("user", updatedUser); 
	   return "edit_passanger"; 
	} 
	@PostMapping("/update")
	public String updatedetails(@ModelAttribute("user") AddPassangerEntity alumnientity) {
		AddPassangerEntity status = addpassangerservice.saveupdateddata(alumnientity);
		return"redirect:/edit";
	}
	@GetMapping(value = "/allpassanger")
	public String getHomePage(ModelMap modelmap) {
		modelmap.addAttribute("enquiry",new AddPassangerEntity());
		modelmap.addAttribute("all",addpassangerservice.showAllEnquires());
		modelmap.addAttribute("title","List of Registered Passangers ");
        return "all_passangers";		
	}	
	
}
