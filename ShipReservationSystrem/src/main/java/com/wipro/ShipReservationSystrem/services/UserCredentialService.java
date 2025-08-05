package com.wipro.ShipReservationSystrem.services;

import java.util.Optional;

import com.wipro.ShipReservationSystrem.entity.UserCredential;

public interface UserCredentialService {
	public UserCredential save(UserCredential userCredential);
	public Optional<UserCredential> findByUserName(String userName);

}
