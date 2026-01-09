package com.pravin.airlinebookingrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pravin.airlinebookingentity.AddPassangerEntity;

public interface AddPassangerRepo extends JpaRepository<AddPassangerEntity, Integer>{

	AddPassangerEntity findByEmailAndPassword(String email, String password);

	AddPassangerEntity findByEmail(String email);

}
