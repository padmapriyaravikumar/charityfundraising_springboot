package com.example.MyFirstProject.controller_pack;

import java.util.List;
import java.util.Map;
import java.util.Optional;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.MyFirstProject.Service_Pack.Service_Charity;
import com.example.MyFirstProject.Service_Pack.Service_Class;
import com.example.MyFirstProject.Service_Pack.Service_Donation;
import com.example.MyFirstProject.Service_Pack.Service_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Charity;
import com.example.MyFirstProject.entity_pack.Entity_Class;
import com.example.MyFirstProject.entity_pack.Entity_Donation;
import com.example.MyFirstProject.entity_pack.Entity_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Transparency;
import com.example.MyFirstProject.entity_pack.Entityclass_DonorRegistration;

@RestController
public class Controller_Class {
	@Autowired
	Service_Donation serdon;

	@Autowired()
	Service_Class service;
	@Autowired()
	Service_Charity service_charity;
	@Autowired
	Service_Requirement service_req;
	@GetMapping("/fetchlogindata/{email}")
	public String fetchlogindata(@PathVariable String email , @RequestParam String password)
	{
		return service.fetchandcheckData(email,password) ? "Login Successfully" : "Invalid username or password";
	}
	@PostMapping("/adddonor")
	public String  addDonor(@RequestBody Entityclass_DonorRegistration data1)
	{
		return service.addDonorDetails(data1);

	}
	@GetMapping("/searchdonor")
	public List<Entityclass_DonorRegistration> searchDonor()
	{
		return service.searchDonorList();
		
	}
	@PutMapping("/updatedonorprofile")
	public String updatedonorprofile(@RequestParam String usercode, @RequestBody Entityclass_DonorRegistration data ) {
		return service.updateDonorProfile(usercode,data);
	}
	
	@GetMapping("/logindonor")
	public String  logindonor(@RequestParam String email,@RequestParam String password)
	{
				return service.loginAsDonor(email,password);
	}
	
	@GetMapping("/searchcharitybylocation")
	public ResponseEntity<Object> searchcharitybylocation(@RequestParam String location)
	{
		return service_charity.searchCharityByLocation(location);
	}
	@GetMapping("/searchcharityBylocationstartsWith")
	public ResponseEntity<Object> searchcharitybylocationstarts(@RequestParam String location)
	{
		return service_charity.searchCharityByLocationStarts(location);
	}
	@GetMapping("/searchcharitybylocationendswith")
	public ResponseEntity<Object> searchcharitybylocationends(@RequestParam String location)
	{
		return service_charity.searchCharityByLocationEnds(location);
	}
	@GetMapping("/searchcharitybyname")
	public ResponseEntity<Object> searchcharitybyname(@RequestParam String name)
	{
		return service_charity.searchCharityByName(name);
	}
	
	@GetMapping("/findrequirement")
	public ResponseEntity<Object> findrequirement(@RequestParam String charitycode)
	{
		return service_req.findRequirement(charitycode);
	}
	
	@GetMapping("/getdonordontaion")
	public Entityclass_DonorRegistration getdonor(@RequestParam String donorid)
	{
		return service.getdonorDonation(donorid);
//		
	}
	@GetMapping("/gettransparency")
	
	public Map<String,List<Entity_Transparency>> gettrans()
	{
		return service.getTransparency();
	}
	
	
	
	
	
	
	
	
	
//	public List
		
	
	@PutMapping("/updateprofileDonor")
	public String updatedonorprofile(@RequestBody Entityclass_DonorRegistration data,@RequestParam String loginDonorId)
	{
		return service.updateProfileOfDonor(data,loginDonorId);
	}
	
//	@Value(donorId)
//	@PostMapping("/createuser")
//	public Entity_Class createUser(@RequestBody Entity_Class data)
//	{
//		return service.createuserdata(data);
//	}
	
}

//	@PostMapping("/donateamountbydonor")
//	public String donateamount(@RequestBody Entity_Donation data)
//	{
//		try {
//			return serdon.donateAmount(data);			
//		} catch (Exception e) {
//			// TODO: handle exception
//			
//			return e.getMessage();
//		}
////		return null;
//	}