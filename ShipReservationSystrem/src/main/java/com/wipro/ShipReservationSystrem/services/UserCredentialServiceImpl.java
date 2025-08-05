package com.wipro.ShipReservationSystrem.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.ShipReservationSystrem.Repository.ShipDetailsDAO;
import com.wipro.ShipReservationSystrem.Repository.ShipReservationRepo;
import com.wipro.ShipReservationSystrem.entity.ShipDetails;
import com.wipro.ShipReservationSystrem.entity.UserChangePassWord;
import com.wipro.ShipReservationSystrem.entity.UserCredential;

import jakarta.servlet.http.HttpSession;


@Service
public class UserCredentialServiceImpl implements UserCredentialService {
	@Autowired
	ShipReservationRepo repo;
	@Autowired
	ShipDetailsDAO dao;
	@Autowired
	HttpSession httpSession;
	
	UserCredential credential;
	
	@Override
	public UserCredential save(UserCredential userCredential) {
		return repo.save(userCredential);
	}

	@Override
	public Optional<UserCredential> findByUserName(String userName) {
		Optional<UserCredential> user=repo.findByUserName(userName);
	
		return user;
	}
	
	public ModelAndView loginCheck(Optional<UserCredential> user,UserCredential c) {
		ModelAndView mv=new ModelAndView();
		if(user.isPresent()) {
		credential=user.get();
		if(credential.getUserPassword().equals(c.getUserPassword())) {
			httpSession.setAttribute("user", c);
			mv=loadList();
			mv.addObject("msg","login Succesfull");
			mv.setViewName("menu");
			return mv;	
		}
		else { 
			mv.addObject("msg","Password Wrong");
			mv.setViewName("home");
			return mv;
		}
		}
		else { mv.addObject("msg","user notFound");
		mv.setViewName("home");
			return mv;}
	}
	
	public ModelAndView registerCheck(Optional<UserCredential> user,UserCredential c) {
		if(!user.isPresent()) {
		repo.save(c);
		ModelAndView mv=new ModelAndView();
		mv.addObject("msg","user successfully register");
		System.out.println("regi");
		mv.setViewName("home");
		return mv;
		
		}
		else {
			System.out.println("notregi");
			ModelAndView mv=new ModelAndView();
			mv.addObject("msg","User is Present");
			mv.setViewName("register");
			return mv;
		}
	}
	
	public ModelAndView passChangeCheck(Optional<UserCredential> user,UserChangePassWord c) {
		if(user.isPresent()) {
		if(c.getUserOldPassword().equals(user.get().getUserPassword())) {
		UserCredential up=new UserCredential(user.get().getUserId(), user.get().getUserName(), c.getUserNewPassword());
		repo.save(up);
		ModelAndView mv=new ModelAndView();
		mv.addObject("msg","user successfully Changed Password");
		mv.setViewName("home");
		return mv;
		}
		else {
			ModelAndView mv=new ModelAndView();
			mv.addObject("msg","user Old Password is Wrong ");
			mv.setViewName("changePassword");
			return mv;
		}
		
		}
		else {
			ModelAndView mv=new ModelAndView();
			mv.addObject("msg","User not found");
			mv.setViewName("changePassword");
			return mv;
		}
	}
	
	public ModelAndView loadList() {
		List<ShipDetails> l=(List<ShipDetails>) dao.findAll();
		ModelAndView mv=new ModelAndView();
		mv.addObject("list",l);
		return mv;
	}


}
