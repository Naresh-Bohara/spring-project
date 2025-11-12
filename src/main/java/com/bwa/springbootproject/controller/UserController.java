package com.bwa.springbootproject.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bwa.springbootproject.model.User;
import com.bwa.springbootproject.service.UserService;
import com.bwa.springbootproject.util.VerifyRecaptcha;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping({"/", "/login"})
    public String getLogin() {
        return "LoginForm";
    }

    @PostMapping("/login")
    public String postLogin(@ModelAttribute User user, Model model, HttpSession session, @RequestParam("g-recaptcha-response") String gCode) throws IOException {
    	
    	if (VerifyRecaptcha.verify(gCode)) {
    	    User usr = userService.loginUser(user.getUsername(), user.getPassword());
    	    if (usr != null) {
    	        log.info("--------login success----------");
    	        session.setAttribute("activeUser", usr);
    	        session.setMaxInactiveInterval(500);
    	        return "redirect:/home";
    	    } else {
    	        log.info("--------invalid user----------");
    	        model.addAttribute("message", "User not found. Please check your credentials.");
    	        return "LoginForm";
    	    }
    	} else {
    	    model.addAttribute("message", "reCAPTCHA verification failed!");
    	    return "LoginForm";
    	}
    }


    @GetMapping("/signup")
    public String getSignup() {
        return "SignupForm";
    }

    @PostMapping("/signup")
    public String postSignup(@ModelAttribute User user) {
        userService.userSignup(user);
        return "LoginForm";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
    	log.info("--------logout success----------");
        session.invalidate(); 
        return "LoginForm";
    }

    @GetMapping("/home")
    public String getHome(HttpSession session) {
        if (session.getAttribute("activeUser") == null) {
            return "LoginForm";
        }
        return "Home";
    }
    
    @GetMapping("/profile")
    public String getProfile(HttpSession session) {
    	 if (session.getAttribute("activeUser") == null) {
             return "LoginForm";
         }
    	return "Profile";
    }

}
