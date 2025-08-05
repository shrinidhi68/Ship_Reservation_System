package com.wipro.ShipReservationSystrem.services;

import java.util.List;
import java.util.Optional;

import com.wipro.ShipReservationSystrem.entity.ShipDetails;

public interface ShipDetailsService{
	public ShipDetails save(ShipDetails details);
	public List<ShipDetails> findAll();
	public void deleteById(String id);
	public ShipDetails update(ShipDetails details);
	public boolean findById(ShipDetails details);

}
