package com.wipro.ShipReservationSystrem.Repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.wipro.ShipReservationSystrem.entity.UserCredential;

@Repository
public interface ShipReservationRepo extends CrudRepository<UserCredential,Integer> {
	Optional<UserCredential> findByUserName(String userName);

}
