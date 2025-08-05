package com.wipro.ShipReservationSystrem.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.ShipReservationSystrem.Repository.ShipDetailsDAO;
import com.wipro.ShipReservationSystrem.entity.Bookings;
import com.wipro.ShipReservationSystrem.entity.ShipDetails;

import jakarta.servlet.http.HttpSession;


@Service
public class ShipDeatilsServiceImpl implements ShipDetailsService {
	@Autowired
	ShipDetailsDAO dao;
	@Autowired
	HttpSession httpSession;
	@Autowired
	UserCredentialServiceImpl credentialServiceImpl;

	@Override
	public ShipDetails save(ShipDetails details) {
		// TODO Auto-generated method stub
		return dao.save(details);
	}

	@Override
	public List<ShipDetails> findAll() {
		// TODO Auto-generated method stub
		List<ShipDetails> l=(List<ShipDetails>) dao.findAll();
		
		return l;
	}

	@Override
	public void deleteById(String id) {
		// TODO Auto-generated method stub
		dao.deleteById(id);
	}

	@Override
	public ShipDetails update(ShipDetails details) {
		// TODO Auto-generated method stub
		return dao.save(details);
	}

	@Override
	public boolean findById(ShipDetails details) {
		// TODO Auto-generated method stub
		Optional<ShipDetails> l=dao.findById(details.getShipId());
		if(l.isPresent()) {
			return false;
		}
		else {
			return true;
		}
	}
	
	public ModelAndView addShipCheck(ShipDetails details) {
		ModelAndView mv= new ModelAndView();
		if(findById(details)) {
			if(httpSession.getAttribute("user")!=null) {
				save(details);
				mv.addObject("msg","ShipDetails Added Successfully!");
				mv.setViewName("addShip");
				return mv;
				}else {
					 mv.addObject("msg","your login session time out,please login");
					 mv.setViewName("home");
					 return mv;
				}
		}
		else {
			mv.addObject("msg","ShipId Should Be Unique");
			mv.setViewName("addShip");
			return mv;
		}
	}
	
	public ModelAndView backMenu() {
		if(httpSession.getAttribute("user")!=null) {
			System.out.println("hello");
			ModelAndView mv= new ModelAndView();
			mv=credentialServiceImpl.loadList();
			mv.addObject("msg","");
			mv.setViewName("menu");
			return mv;
		}
		else {
			
			ModelAndView mv= new ModelAndView().addObject("msg","your login session time out,please login");
			 mv.setViewName("home");
			 return mv;
		}
		
	}
	
	public ShipDetails finByName(String name) {
		return dao.findByShipName(name);
	}
	
	public Optional<ShipDetails> findByShipId(String Id){
		Optional<ShipDetails> l=dao.findById(Id);
		return l;
	}
}
