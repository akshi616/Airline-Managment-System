package com.pravin.airlinebookingentity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
public class FlightCancelledEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sn;
	private String name;
	private String journeydate;
	private String flightcode;
	private String flightclass;
	private String ticketid;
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
	public String getTicketid() {
		return ticketid;
	}
	public void setTicketid(String ticketid) {
		this.ticketid = ticketid;
	}
	public FlightCancelledEntity(Integer sn, String name, String journeydate, String flightcode, String flightclass,
			String ticketid) {
		super();
		this.sn = sn;
		this.name = name;
		this.journeydate = journeydate;
		this.flightcode = flightcode;
		this.flightclass = flightclass;
		this.ticketid = ticketid;
	}
	public FlightCancelledEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "FlightCancelledEntity [sn=" + sn + ", name=" + name + ", journeydate=" + journeydate + ", flightcode="
				+ flightcode + ", flightclass=" + flightclass + ", ticketid=" + ticketid + "]";
	}

}
