package com.example.MyFirstProject.controller_pack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.MyFirstProject.Service_Pack.Service_Donation;
import com.example.MyFirstProject.entity_pack.Entity_Donation;

@RestController
public class Controller_Donation {

	
	@Autowired
	Service_Donation ser;
	@PostMapping("/donateamount")
	public String donateamount(@RequestBody Entity_Donation data)
	{
		try {
			return ser.donateAmount(data);			
		} catch(Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
	}
	@GetMapping("/getdonation")
	public List<Entity_Donation> getdonation()
	{
		return ser.getDonationDetails();
	}

}
