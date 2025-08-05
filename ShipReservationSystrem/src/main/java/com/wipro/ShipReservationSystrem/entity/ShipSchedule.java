package com.wipro.ShipReservationSystrem.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="shipSchedule")
public class ShipSchedule {
	
	@Id
	private String sId;
	
	@OneToOne(cascade = CascadeType.REFRESH)
	@JoinColumn(name="shipId")
	private  ShipDetails shipId;
	
	@OneToOne(cascade = CascadeType.REFRESH)
	@JoinColumn(name="rId")
	private RouteDetails rId;
	
	public ShipSchedule() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String journeyDate;
	
	private String time;
	
	private int seatAvailability;
	
	private int price;

	public ShipSchedule(String sId, ShipDetails shipId, RouteDetails rId, String journeyDate, String time,
			int seatAvailability, int price) {
		super();
		this.sId = sId;
		this.shipId = shipId;
		this.rId = rId;
		this.journeyDate = journeyDate;
		this.time = time;
		this.seatAvailability = seatAvailability;
		this.price = price;
	}

	public String getsId() {
		return sId;
	}

	public void setsId(String sId) {
		this.sId = sId;
	}

	public ShipDetails getShipId() {
		return shipId;
	}

	public void setShipId(ShipDetails shipId) {
		this.shipId = shipId;
	}

	public RouteDetails getrId() {
		return rId;
	}

	public void setrId(RouteDetails rId) {
		this.rId = rId;
	}

	public String getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(String journeyDate) {
		this.journeyDate = journeyDate;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public int getSeatAvailability() {
		return seatAvailability;
	}

	public void setSeatAvailability(int seatAvailability) {
		this.seatAvailability = seatAvailability;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	
	
	

}
