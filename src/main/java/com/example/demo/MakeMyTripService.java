package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MakeMyTripService {

	public Ticket bookTicket(Passenger p) {
		String apiUrl="http://16.171.193.249:8080/book";
		
		RestTemplate restTemp=new RestTemplate();
		ResponseEntity<Ticket> entity = restTemp.postForEntity(apiUrl, p,Ticket.class );
		Ticket ticket=entity.getBody();
		
		return ticket;
	}
	
	public List<Ticket> getTickets(){
		String apiUrl="http://16.171.193.249:8080/tickets";
		
		RestTemplate restTemp=new RestTemplate();
		ResponseEntity<Ticket[]> forEntity = restTemp.getForEntity(apiUrl, Ticket[].class);
		
		Ticket[] tickets=forEntity.getBody();
		
		List<Ticket> list=Arrays.asList(tickets);
		
		return list;
	}
}
