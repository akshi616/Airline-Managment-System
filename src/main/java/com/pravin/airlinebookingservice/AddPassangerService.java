package com.pravin.airlinebookingservice;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pravin.airlinebookingentity.AddPassangerEntity;
import com.pravin.airlinebookingentity.FlightCancelledEntity;
import com.pravin.airlinebookingmodel.AddPassangerModel;
import com.pravin.airlinebookingmodel.PassangerLogin;
import com.pravin.airlinebookingrepo.AddPassangerRepo;
import com.pravin.airlinebookingrepo.FlightCancelledRepo;



@Service
public class AddPassangerService {
	@Autowired
	public AddPassangerRepo addpassangerrepo;
	@Autowired
	public FlightCancelledRepo flightcancelledrepo;

	public void addPassangerToDb(AddPassangerModel addpassangermodel) {
		AddPassangerEntity ape=new AddPassangerEntity();
		ape.setAddress(addpassangermodel.getAddress());
		ape.setAge(addpassangermodel.getAge());
		ape.setDob(addpassangermodel.getDob());
		ape.setEmail(addpassangermodel.getEmail());
		ape.setGender(addpassangermodel.getGender());
		ape.setName(addpassangermodel.getName());
		ape.setNationality(addpassangermodel.getNationality());
		ape.setPassport(addpassangermodel.getPassport());
		ape.setPhone(addpassangermodel.getPhone());
		ape.setPassword(addpassangermodel.getPassword());
		addpassangerrepo.save(ape);	
	}
	public AddPassangerModel userlogin(PassangerLogin passangerlogin) {
		AddPassangerEntity userdata  = addpassangerrepo.findByEmailAndPassword(passangerlogin.getEmail(), passangerlogin.getPassword());
		AddPassangerModel alumnidto=null;
		if(userdata != null) {
			 alumnidto = new AddPassangerModel();
			alumnidto.setEmail(userdata.getEmail());
			alumnidto.setPassword(userdata.getPassword());	
		}
		return alumnidto;	
	}
	public AddPassangerEntity getUserByEmail(String email) {
		 return addpassangerrepo.findByEmail(email); 
	}
	public AddPassangerEntity saveupdateddata(AddPassangerEntity addpassangerentity) {
		AddPassangerEntity saved= addpassangerrepo.save(addpassangerentity);
		return saved;
	}
	public List<AddPassangerEntity> showAllEnquires() {
		return addpassangerrepo.findAll();
	}
	

}
