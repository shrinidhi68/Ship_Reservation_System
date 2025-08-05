package com.wipro.ShipReservationSystrem.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.ShipReservationSystrem.entity.UserChangePassWord;
import com.wipro.ShipReservationSystrem.entity.UserCredential;
import com.wipro.ShipReservationSystrem.services.UserCredentialServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserLoginController {
	@Autowired
	UserCredentialServiceImpl credentialServiceImpl;
	@Autowired
	HttpSession httpSession;
	
	UserCredential credential=new UserCredential();
	
	
	@RequestMapping("/")
	public ModelAndView homePage( ) {
		ModelAndView mv=new ModelAndView();
		mv.setViewName("home");
		return mv;
	}
	@GetMapping("/registerPage")
	public ModelAndView registerPage( ) {
		ModelAndView mv=new ModelAndView();
		mv.setViewName("register");
		return mv;
	}
	
	@GetMapping("/changePasswordPage")
	public String changePasswordPage(Model m) {
		if(httpSession.getAttribute("user")!=null) {
		return "changePassword";
		}
		else {
			m.addAttribute("msg","login session time out,please login");
			return "home";
			}
	}
	@PostMapping("/changePassword")
	public ModelAndView changePassword(UserChangePassWord user) {
		
		Optional<UserCredential> c=credentialServiceImpl.findByUserName(user.getUserName());
		return credentialServiceImpl.passChangeCheck(c, user);	
		}
	
	@PostMapping("/register")
	public ModelAndView insert(UserCredential c) {
		Optional<UserCredential> user=credentialServiceImpl.findByUserName(c.getUserName());
		return credentialServiceImpl.registerCheck(user, c);

	}
	@PostMapping("/login")
	public ModelAndView login(UserCredential c) {
		
		Optional<UserCredential> user=credentialServiceImpl.findByUserName(c.getUserName());
		return credentialServiceImpl.loginCheck(user, c);
		
	}
	@GetMapping("/logout")
	public String logOut() {
		httpSession.removeAttribute("user");
		return "home";
	}
	
	
}
