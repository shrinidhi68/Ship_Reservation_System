package com.wipro.ShipReservationSystrem.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.ShipReservationSystrem.entity.Bookings;
import com.wipro.ShipReservationSystrem.entity.Search;
import com.wipro.ShipReservationSystrem.entity.ShipDetails;
import com.wipro.ShipReservationSystrem.entity.ShipSchedule;
import com.wipro.ShipReservationSystrem.services.BookingsServiceImpl;
import com.wipro.ShipReservationSystrem.services.ShipDeatilsServiceImpl;
import com.wipro.ShipReservationSystrem.services.UserCredentialServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class ShipDetailsController {
	
	@Autowired
	ShipDeatilsServiceImpl deatilsServiceImpl;
	
	@Autowired
	HttpSession httpSession;
	
	@Autowired
	UserCredentialServiceImpl credentialServiceImpl;
	
	@Autowired
	BookingsServiceImpl bookingsServiceImpl;
	
	
	@GetMapping("/delete")
	public ModelAndView deleteShip(String id) {
		ModelAndView mv=new ModelAndView();
		if(httpSession.getAttribute("user")!=null) {

		Optional<ShipDetails> l=deatilsServiceImpl.findByShipId(id);
		ShipDetails details=l.get();
		ShipSchedule schedule=bookingsServiceImpl.findByShip(details);
		if(schedule!=null) {
			List<Bookings> bookings=bookingsServiceImpl.findByShipName(schedule);
			if(bookings!=null) {
				mv=credentialServiceImpl.loadList();
				mv.addObject("msg","ship is booked by passenger you cannot delete now");
				mv.setViewName("menu");
				return mv;
				
			}
			else {
				deatilsServiceImpl.deleteById(id);
				mv=credentialServiceImpl.loadList();
				mv.addObject("msg",id+" ship deleted");
				mv.setViewName("menu");
				return mv;
			}
		}
		else {
			deatilsServiceImpl.deleteById(id);
			mv=credentialServiceImpl.loadList();
			mv.addObject("msg",id+" ship deleted");
			mv.setViewName("menu");
			return mv;
		}
		}
		else {
			mv.addObject("msg","login session time out,please login");
			mv.setViewName("home");
			return mv;
			}
		
	}
	
	@GetMapping("/login/addship")
	public ModelAndView addShipPage() {
		if(httpSession.getAttribute("user")!=null) {
			ModelAndView mv= new ModelAndView();
			mv.setViewName("addShip");
			return mv;
		}
		else {
			
			ModelAndView mv= new ModelAndView().addObject("msg","please login");
			 mv.setViewName("home");
			 return mv;
		}
	}
	
	@RequestMapping("/backMenu")
	public ModelAndView menuPage() {
		ModelAndView mv= new ModelAndView();
		mv=deatilsServiceImpl.backMenu();
		return mv;
	}
	
	@PostMapping("/addship/add")
	public ModelAndView addShip(ShipDetails details) {
		ModelAndView mv= new ModelAndView();
		mv=deatilsServiceImpl.addShipCheck(details);
		return mv;	
	}
	
	@RequestMapping("/login/updatePage")
	public ModelAndView updateShipPage(@RequestParam("id") String id,@RequestParam("name") String shipName,
			@RequestParam("model") String shipModel,@RequestParam("capacity") long shipCapacity,
		@RequestParam("km") int perKM) {
		ModelAndView mv=new ModelAndView();
		if(httpSession.getAttribute("user")!=null) {

		ShipDetails details=new ShipDetails(id,shipName,shipModel,shipCapacity,perKM);
		mv.addObject("d",details);
		mv.setViewName("updateShip");
		return mv;
		}
		else {
			mv.addObject("msg","login session time out,please login");
			mv.setViewName("home");
			return mv;
			}
	}
	
	@PostMapping("/login/updateShip")
	public ModelAndView updateShip(ShipDetails details) {
		ModelAndView mv=new ModelAndView();
		deatilsServiceImpl.update(details);
		mv.addObject("msg",details.getShipId()+" Updated Successfully!");
		mv.setViewName("updateShip");
		return mv;
	}
	
	@GetMapping("/login/viewShip")
	public ModelAndView viewShip() {
		ModelAndView mv= new ModelAndView();
		if(httpSession.getAttribute("user")!=null) {

		mv=credentialServiceImpl.loadList();
		mv.setViewName("viewShip");
		return mv;
		}
		else {
			mv.addObject("msg","login session time out,please login");
			mv.setViewName("home");
			return mv;
			}
	}
	
	@GetMapping("/viewBookingPage")
	public ModelAndView viewBookingPage() {
		ModelAndView mv=new ModelAndView();

		if(httpSession.getAttribute("user")!=null) {

		mv.setViewName("viewBookingDetails");
		return mv;
		}
		else {
			mv.addObject("msg","login session time out,please login");
			mv.setViewName("home");
			return mv;
			}
	}
	
	@PostMapping("/search")
	public ModelAndView search(Search name) {
		ModelAndView mv=new ModelAndView();
		ShipDetails details=deatilsServiceImpl.finByName(name.getName());
		ShipSchedule sched=null;
		List<Bookings> bookings=null;
		
		if(details!=null) {
		sched=bookingsServiceImpl.findByShip(details);
		if(sched!=null) {
			bookings=bookingsServiceImpl.findByShipName(sched);
			if(bookings!=null) {
			mv.addObject("list",bookings);
			}else {
				mv.addObject("msg","No passenger booked this ship");
			}
			}
			else {
				mv.addObject("msg","Ship is not Scheduled");
			}
		
		}else {
			mv.addObject("msg","enter ship name correctly or there is no ship");
		}
		
		
		mv.setViewName("viewBookingDetails");
		return mv;
	}
	

}
