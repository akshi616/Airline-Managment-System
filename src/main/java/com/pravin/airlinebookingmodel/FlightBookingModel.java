package com.pravin.airlinebookingmodel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class FlightBookingModel {
	
	private Integer sn;
	private String name;
	private String journeydate;
	private String flightcode;
	private String flightclass;
	public Integer getSn() {
		return sn;
	}
	public void setSn(Integer sn) {
		this.sn = sn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJourneydate() {
		return journeydate;
	}
	public void setJourneydate(String journeydate) {
		this.journeydate = journeydate;
	}
	public String getFlightcode() {
		return flightcode;
	}
	public void setFlightcode(String flightcode) {
		this.flightcode = flightcode;
	}
	public String getFlightclass() {
		return flightclass;
	}
	public void setFlightclass(String flightclass) {
		this.flightclass = flightclass;
	}
	public FlightBookingModel(Integer sn, String name, String journeydate, String flightcode, String flightclass) {
		super();
		this.sn = sn;
		this.name = name;
		this.journeydate = journeydate;
		this.flightcode = flightcode;
		this.flightclass = flightclass;
	}
	public FlightBookingModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "FlightBookingModel [sn=" + sn + ", name=" + name + ", journeydate=" + journeydate + ", flightcode="
				+ flightcode + ", flightclass=" + flightclass + "]";
	}
	

}
