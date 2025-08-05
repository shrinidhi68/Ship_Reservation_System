package com.wipro.ShipReservationSystrem.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.wipro.ShipReservationSystrem.entity.ShipDetails;
import com.wipro.ShipReservationSystrem.entity.ShipSchedule;

@Repository
public interface ShipScheduleDAO extends CrudRepository<ShipSchedule,String> {
	public ShipSchedule findByShipId(ShipDetails s);

}
