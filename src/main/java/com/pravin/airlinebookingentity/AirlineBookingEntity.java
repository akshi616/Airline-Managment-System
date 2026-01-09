package com.pravin.airlinebookingentity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

public class AirlineBookingEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sn;
	private String source;
	private String destination;
	private String price;
	private String flightCode;
	private String flightName;
	private String journeyTime;
	public Integer getSn() {
		return sn;
	}
	public void setSn(Integer sn) {
		this.sn = sn;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getFlightCode() {
		return flightCode;
	}
	public void setFlightCode(String flightCode) {
		this.flightCode = flightCode;
	}
	public String getFlightName() {
		return flightName;
	}
	public void setFlightName(String flightName) {
		this.flightName = flightName;
	}
	public String getJourneyTime() {
		return journeyTime;
	}
	public void setJourneyTime(String journeyTime) {
		this.journeyTime = journeyTime;
	}
	public AirlineBookingEntity(Integer sn, String source, String destination, String price, String flightCode,
			String flightName, String journeyTime) {
		super();
		this.sn = sn;
		this.source = source;
		this.destination = destination;
		this.price = price;
		this.flightCode = flightCode;
		this.flightName = flightName;
		this.journeyTime = journeyTime;
	}
	public AirlineBookingEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "AirlineBookingEntity [sn=" + sn + ", source=" + source + ", destination=" + destination + ", price="
				+ price + ", flightCode=" + flightCode + ", flightName=" + flightName + ", journeyTime=" + journeyTime
				+ "]";
	}
	

	
	

}
