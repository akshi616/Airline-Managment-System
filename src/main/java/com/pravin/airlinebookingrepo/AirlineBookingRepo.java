package com.pravin.airlinebookingrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pravin.airlinebookingentity.AirlineBookingEntity;

public interface AirlineBookingRepo  extends JpaRepository<AirlineBookingEntity, Integer>{

}
