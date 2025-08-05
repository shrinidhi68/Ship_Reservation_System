package com.wipro.ShipReservationSystrem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="routeDetails")
public class RouteDetails {
	
	@Id
	private String rId;
	
	private String source;
	 
	private String destination;
	
	private int km;

	public String getRid() {
		return rId;
	}

	public void setRid(String rid) {
		this.rId = rid;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}

	public RouteDetails(String rid, String source, String destination, int km) {
		super();
		this.rId = rid;
		this.source = source;
		this.destination = destination;
		this.km = km;
	}

	public RouteDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
