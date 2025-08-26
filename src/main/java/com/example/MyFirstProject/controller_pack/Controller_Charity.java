package com.example.MyFirstProject.controller_pack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.MyFirstProject.Service_Pack.Service_Charity;
import com.example.MyFirstProject.Service_Pack.Service_Donation;
import com.example.MyFirstProject.Service_Pack.Service_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Charity;
import com.example.MyFirstProject.entity_pack.Entity_Donation;
import com.example.MyFirstProject.entity_pack.Entity_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Transparency;

@RestController
public class Controller_Charity {

			@Autowired
			Service_Charity service;
			@Autowired
			Service_Requirement servicereq;
			@Autowired
			Service_Donation serdon;
			
			@PostMapping("/insertcharitydetails")
			public String insertdetails(@RequestBody Entity_Charity data)
			{
				return service.insertDetails(data);
			}
			@GetMapping("/searchcharity")
			public List<Entity_Charity> searchcharity()
			{
				
				return service.searchCharityByLocation();
			}
			@DeleteMapping("/deletecharity/{charityId}")
			public String deleteCharity(@PathVariable int charityId)
			{
				
				return service.deleteCharityById(charityId);
			}
			@GetMapping("/loginascharity")
			public String loginascharity(@RequestParam String charityemail,@RequestParam String password)
			{
				return service.LoginAsCharity(charityemail,password);
					
			}
			@PutMapping("/updatecharityprofile")
			public String updatecharityprofile(@RequestBody Entity_Charity data,@RequestParam String loginCharityId)
			{
				return service.updateCharityProfile(data,loginCharityId);
			}
			@PutMapping("/updaterequirementbycharity")
			public String updaterequirement(@RequestBody Entity_Requirement data,@RequestParam int id )
			{
				return servicereq.updateRequirementByCharity(data,id);
			}
			@PostMapping("/addtransparency")
			public String addtransparency(@RequestBody Entity_Transparency data)
			{
				return service.addTransparency(data);
				
			}
			
			
			
			
			
			
			
//			@DeleteMapping("/deleterequirementbycharity/{charityId}")
//			public String deleterequirementbycharity(@PathVariable String charityId)
//			{
//				return servicereq.deleteRequirementByCharity(charityId);
//			}
//			@GetMapping("/deletereq/{CharityId}")
//			public String deletereq(@PathVariable int CharityId)
//			{
//				
//				return servicereq.deleteRequirement(CharityId);
//				
//			}
			
//			@GetMapping("/searchdonationbydonor")
//			public List<Entity_Donation> searchdonationbydonor(@RequestParam int charityId)
//			{
//				return  serdon.searchDonationByDonor(charityId);
//			}
			
//			@PostMapping("/addrequirement")
//			public String addrequirement(@RequestBody Entity_Requirement data)
//			{
//				
//				return servicereq.AddandUpdateRequirement(data);
//			}
			
//			@PostMapping("/updaterequirementByrelation")
//			public Entity_Requirement updaterequirement(@RequestBody Entity_Requirement data)
//			{
//				return servicereq.updaterequirementbyRelation(data);
//			}
			
}
