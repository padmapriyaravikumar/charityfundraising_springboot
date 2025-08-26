package com.example.MyFirstProject.Service_Pack;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.MyFirstProject.entity_pack.Entity_Charity;
import com.example.MyFirstProject.entity_pack.Entity_Requirement;
import com.example.MyFirstProject.entity_pack.Entity_Transparency;
import com.example.MyFirstProject.repository_pack.Repository_Charity;
import com.example.MyFirstProject.repository_pack.Repository_Requiremen;
import com.example.MyFirstProject.repository_pack.repository_transparency;

@Service
public class Service_Charity {

	@Autowired 
	Repository_Charity repo;
	@Autowired
	Repository_Requiremen reporeq;
	@Autowired
	repository_transparency repotra;

	
		public String insertDetails(Entity_Charity data)
		{
			if(repo.existsByCharityemail(data.getCharityemail()))
			{
				return "Charity is already exists";
			}
			else
			{
				repo.save(data);
				return "Registered Successfully!!!!!";
			}
		}
		public List<Entity_Charity> searchCharityByLocation() {
			
			return repo.findAll();

		}
		public String deleteCharityById(int charityId) {
			if(repo.existsById(charityId))
			{
				repo.deleteById(charityId);
				return "Charity Deleted Succesfully";
			}
			else
			{
				return charityId+" charity Not found";
			}
		}
		public String LoginAsCharity(String charityemail, String password) {
			// TODO Auto-generated method stub
			List<Entity_Charity> chlist=repo.findByCharityemailAndPassword(charityemail,password);
			if(chlist.size()==1)
			{
				Entity_Charity objch=chlist.get(0);
				 
				return  objch.getCharitycode();
			}
			else
			{
				return "Invalid username or Password";
			}
			
			
		}
		public String updateCharityProfile(Entity_Charity data,String loginCharityId) {
			Entity_Charity user=repo.findByCharitycode(loginCharityId);
			if(user!=null)
			{
				if(data.getCharityaccountid()!=0)
				user.setCharityaccountid(data.getCharityaccountid());
				if(data.getCharityemail()!=null)
				user.setCharityemail(data.getCharityemail());
				if(data.getCharityname()!=null)
				user.setCharityname(data.getCharityname());
				if(data.getLocation()!=null)
				user.setLocation(data.getLocation());
				if(data.getPhoneno()!=0)
				user.setPhoneno(data.getPhoneno());
				if(data.getPassword()!=null)
					user.setPassword(data.getPassword());
				
				repo.save(user);
				
				return "Updated Successfully";
			}
			else
			{
				return "Charity Doesnot exists"+data.getCharityname();
			}
		}
		public ResponseEntity<Object> searchCharityByLocation(String location) {
			List<Entity_Charity> obj=repo.findByLocationContains(location);

			if(obj.size()!=0)
			{
			List<String>listofcharity=new ArrayList<>();
			
			for(Entity_Charity ch:obj)
			{
				listofcharity.add(ch.getCharitycode());
			}
			return ResponseEntity.ok(listofcharity);
			}
			else
			{
				return ResponseEntity.ok("Charity is not available in this Location");
			}
			
		}
		public ResponseEntity<Object> searchCharityByName(String name) {
			
			List<Entity_Charity>obj= repo.findByCharitynameContains(name);
			List<String>listofcharity=new ArrayList<>();
			if(obj.size()!=0)
			{
				for(Entity_Charity ch:obj)
				{
					listofcharity.add(ch.getCharitycode());
				}
				return ResponseEntity.ok(listofcharity);
			}
			else
			{
				return ResponseEntity.ok("Charity is not available for this name ");
			}
//				listofcharity.clear();
		}
		public Entity_Charity addRequirementByRelation(Long charityid,Long fund, List<String> requirements) {
			Entity_Charity charity = null;
			if(repo.existsByCharityid(charityid))
			{
			 charity=repo.findByCharityid(charityid);
			}
			
			
			for(String req:requirements)
			{
				Entity_Requirement obj=new Entity_Requirement();
//				obj.setFundrequired();
				obj.setRequirementitem(req);
				obj.setCharitycode("C-25-"+charityid);
				obj.setCharity(charity);
				obj.setCharityname(charity.getCharityname());
				obj.setFundrequired(fund);
				
				
				reporeq.save(obj);
				
			}
			
			return charity;
			
			
			
		}
		public ResponseEntity<Object> searchCharityByLocationStarts(String location) {
			List<Entity_Charity> obj=repo.findByLocationStartsWith(location);
//			System.out.println(obj.size());
			if(obj.size()!=0)
			{
			List<String>listofcharity=new ArrayList<>();
			
			for(Entity_Charity ch:obj)
			{
				listofcharity.add(ch.getCharitycode());
			}
			return ResponseEntity.ok(listofcharity);
			}
			else
			{
				return ResponseEntity.ok("Charity is not available in this Location");
			}
		}
		public ResponseEntity<Object> searchCharityByLocationEnds(String location) {
			List<Entity_Charity> obj=repo.findByLocationEndsWith(location);
//			System.out.println(obj.size());
			
			if(obj.size()!=0)
			{
			List<String>listofcharity=new ArrayList<>();
			
			for(Entity_Charity ch:obj)
			{
				listofcharity.add(ch.getCharitycode());
			}
			return ResponseEntity.ok(listofcharity);
			}
			else
			{
				return ResponseEntity.ok("Charity is not available in this Location");
			}
		}
		public String addTransparency(Entity_Transparency data) {
			repotra.save(data);
			return "Updated Successfully";
		}
		
		
		
		
		
		
		
}
