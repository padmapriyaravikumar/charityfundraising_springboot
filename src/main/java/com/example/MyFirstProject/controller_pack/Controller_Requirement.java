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
import com.example.MyFirstProject.Service_Pack.Service_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Charity;
import com.example.MyFirstProject.entity_pack.Entity_Requirement;


@RestController
public class Controller_Requirement {
		@Autowired
		Service_Requirement service;
		@Autowired
		Service_Charity sercharity;
		@PutMapping("/updaterequirement/{id}")
		public String updateRequirement(@PathVariable int id,@RequestBody Entity_Requirement data)
		{
			return service.updateRequiredmentById(id, data);
		}
		
		@PostMapping("/addrequirementbyRelation")
		public Entity_Charity addrequirementbyRelation(@RequestParam long charityid,@RequestParam Long fund,@RequestParam List<String> requirements)
		{
			return sercharity.addRequirementByRelation(charityid,fund,requirements);
		}
		@GetMapping("/pagination")
		
		public List<Entity_Requirement> fetchPageDetails(@RequestParam int pageno,@RequestParam int pagesize,@RequestParam String columnnameforSort)
		{
			return service.fetchPage(pageno, pagesize, columnnameforSort);
		}
		
		
		
}
//		@GetMapping("/searchrequirement")
//		public Entity_Requirement searchrequirement(@RequestParam String charityname)
//		{
//			return service.searchByName(charityname);
//		}
//		@DeleteMapping("/deleterequirement/{charityId}")
//		public String deleterequirement(@PathVariable int charityId)
//		{
//			return service.deleteRequirementById(charityId);
//		}

//		@PostMapping("/insertrequirement")
//		public Entity_Requirement insertdetails(@RequestBody Entity_Requirement data)
//		{
//			return service.insertrequirementdetail(data);
//		}