package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/book")
	public String bookTicket(Model model){
		
		model.addAttribute("passenger",new Passenger());
		
		return "bookTicket";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(@ModelAttribute Passenger p, Model model){
		
		Ticket ticket = service.bookTicket(p);
		model.addAttribute("msg", "Ticket Booked! Your ticket number is "+ ticket.getTicketNum());
		model.addAttribute("passenger",new Passenger());
		return "bookTicket";
	}
	
	@GetMapping("/tickets")
	public String getTickets(Model model){
		List<Ticket> list = service.getTickets();
		
		model.addAttribute("tickets",list);
		
		
		return "index";
	}
}
