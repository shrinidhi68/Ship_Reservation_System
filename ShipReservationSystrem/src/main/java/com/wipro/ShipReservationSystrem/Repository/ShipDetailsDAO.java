package com.wipro.ShipReservationSystrem.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.wipro.ShipReservationSystrem.entity.ShipDetails;

@Repository
public interface ShipDetailsDAO extends CrudRepository<ShipDetails,String>  {
	public ShipDetails findByShipName(String name);

}
