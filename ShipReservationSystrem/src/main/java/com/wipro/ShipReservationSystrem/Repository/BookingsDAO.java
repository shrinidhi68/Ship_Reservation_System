package com.wipro.ShipReservationSystrem.Repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.wipro.ShipReservationSystrem.entity.Bookings;
import com.wipro.ShipReservationSystrem.entity.ShipSchedule;
@Repository
public interface BookingsDAO extends CrudRepository<Bookings, String> {
	public List<Bookings> findBysId(ShipSchedule ship);

}
