package com.wipro.ShipReservationSystrem.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ShipReservationSystrem.Repository.BookingsDAO;
import com.wipro.ShipReservationSystrem.Repository.ShipScheduleDAO;
import com.wipro.ShipReservationSystrem.entity.Bookings;
import com.wipro.ShipReservationSystrem.entity.ShipDetails;
import com.wipro.ShipReservationSystrem.entity.ShipSchedule;

@Service
public class BookingsServiceImpl implements BookingsService {
	@Autowired
	BookingsDAO bookingsDAO;
	@Autowired
	ShipScheduleDAO dao;

	@Override
	public List<Bookings> findAll() {
		// TODO Auto-generated method stub
		return (List<Bookings>) bookingsDAO.findAll();
	}
	public ShipSchedule findByShip(ShipDetails details) {
		return dao.findByShipId(details);
	}
	public List<Bookings> findByShipName(ShipSchedule schedule){
		return bookingsDAO.findBysId(schedule);
	}
	

}
