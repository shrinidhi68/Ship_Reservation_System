package com.wipro.ShipReservationSystrem.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bookings")
public class Bookings {

	@Id
	private String bId;
	
	@ManyToOne(cascade =CascadeType.REFRESH)
	@JoinColumn(name="passId")
	private PassengerProfile passId;
	
	@ManyToOne(cascade =CascadeType.REFRESH)
	@JoinColumn(name="sId")
	private ShipSchedule sId;
	
	private String payment;

	public String getbId() {
		return bId;
	}

	public void setbId(String bId) {
		this.bId = bId;
	}

	public PassengerProfile getPassId() {
		return passId;
	}

	public void setPassId(PassengerProfile passId) {
		this.passId = passId;
	}

	public ShipSchedule getsId() {
		return sId;
	}

	public void setsId(ShipSchedule sId) {
		this.sId = sId;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	public Bookings() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Bookings(String bId, PassengerProfile passId, ShipSchedule sId, String payment) {
		super();
		this.bId = bId;
		this.passId = passId;
		this.sId = sId;
		this.payment = payment;
	}
	
	
	
}
