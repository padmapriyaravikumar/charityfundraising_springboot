package com.example.MyFirstProject.Service_Pack;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;


import com.example.MyFirstProject.entity_pack.Entity_Requirement;
import com.example.MyFirstProject.repository_pack.Repository_Requiremen;


@Service
public class Service_Requirement {
		@Autowired 
		Repository_Requiremen repo;
//		public Entity_Requirement insertrequirementdetail(Entity_Requirement data)
//		{
//			
//			return repo.save(data);
//		}
		public String  updateRequiredmentById(@PathVariable int  id,Entity_Requirement data)
		{
			if(repo.existsById(id))
			{
				repo.save(data);
				return "Charity Requirement Updated Succesfully";
			}
			else
			return id+" Charity Does not exist"; 
		}
		public Entity_Requirement searchByName(String charityname) {
			// TODO Auto-generated method stub
			return repo.findByCharityname(charityname);
			
		}
		public String deleteRequirementById(int charityId) {
			// TODO Auto-generated method stub
		if(repo.existsById(charityId))
		{
			repo.deleteById(charityId);
			
			return "Deleted Successfull";
		}
		else
		{
			return charityId+" Charity Not Found";
		}
		}
		public String AddandUpdateRequirement(Entity_Requirement data) {
			
			repo.save(data);
			return "update the requirement successfully";
		}
		public String updateRequirementByCharity(Entity_Requirement data, int id) {
			Optional<Entity_Requirement> user=repo.findById(id);
			if(user.isPresent())
			{
				 
				Entity_Requirement en=user.get();
				 
//				 if(user!=null)
//				 {
					 
					 if(data.getRequirementitem()!=null)
						 en.setRequirementitem(data.getRequirementitem());
					 if(data.getFundrequired()!=0)
						 en.setFundrequired(data.getFundrequired());
					 repo.save(en);
					 return "Updated Succeddfully";
					 
//				 }
				
			}
			else
			{
				return "Charity Not Found";
			}
//			return "Charity Not Found";
		}
		public ResponseEntity<Object> findRequirement(String charitycode) {
			if(repo.existsByCharitycode(charitycode))
			{
				return ResponseEntity.ok(repo.findByCharitycode(charitycode));
			}
			else
			return ResponseEntity.ok("Charity not available");
			
		}
		public String deleteRequirementByCharity(String charityId) {
			if(repo.existsByCharitycode(charityId))
			{
				repo.deleteByCharitycode(charityId);
				return "Deleted Successfully";
			}
			else
			{
				return charityId+"not Available";
			}
		}
		public String deleteRequirement( int charityId) {
			
			if(repo.existsById(charityId))
			{
				repo.deleteById(charityId);
//				repo.deleteByCharitycode(charityId);
				return "Deleted Successfully";
			}
			else
			{
				
				return charityId+"not Available";
			}
			// TODO Auto-generated method stub
		}
		public Entity_Requirement updaterequirementbyRelation(Entity_Requirement data) {
			// TODO Auto-generated method stub
			return repo.save(data);
//			return null;
		}
		public List<Entity_Requirement> fetchPage(int pageno, int pagesize, String columnnameforSort) {
			
				Pageable page = PageRequest.of(pageno, pagesize, Sort.by(columnnameforSort).ascending());
//				find All from pageable 
				return repo.findAll(page).getContent();
			
		}
		
}
