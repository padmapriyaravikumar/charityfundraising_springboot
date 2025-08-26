package com.example.MyFirstProject.Service_Pack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.MyFirstProject.entity_pack.Entity_Class;
import com.example.MyFirstProject.entity_pack.Entity_Transparency;
import com.example.MyFirstProject.entity_pack.Entityclass_DonorRegistration;
import com.example.MyFirstProject.repository_pack.Repository_Donor;
import com.example.MyFirstProject.repository_pack.Repository_class;
import com.example.MyFirstProject.repository_pack.repository_transparency;
@Service
public class Service_Class {

	@Autowired
	Repository_class repo;
	@Autowired
	Repository_Donor repoDonor;
	@Autowired
	repository_transparency repotrans;
		public static void main(String []args)
		{
			String url="jdbc:mysql://localhost:3306/charityfundraisingsystem"; 
			String username="root";
			String password="Selvi#23";
			try(Connection con=DriverManager.getConnection(url,username,password))
			{
				if(con!=null)
				{
					System.out.println("Database established successfully");
				}
				else
				{
					System.out.println("error");
				}
			}
			catch(SQLException e)
			{
				System.out.println("error "+e.getMessage());
			}
		}
		
		public Entity_Class createuserdata(Entity_Class data)
		{
			return repo.save(data);
		}
		public boolean fetchandcheckData(String email ,String password)
		{
			Optional<Entity_Class> user=repo.findById(email);
			if(user.isPresent()) {
				Entity_Class userObj = user.get();
				if(userObj.getPassword().equals(password)) {
					System.out.println("Valid");
					return true;
				} else {
					System.out.println("InValid");
					return false;
				}
			} else {
				return false;
			}
//			
		}
		
		public String addDonorDetails(Entityclass_DonorRegistration data1)
		{
			
			if(repoDonor.existsByEmail(data1.getEmail()))
			{
				return "Donor is already exists";
			}
			else
			{
				repoDonor.save(data1);
				return "Registered sucessfully!!!!";
				
			}
//			return ""
			
		}
		

		public List<Entityclass_DonorRegistration> searchDonorList() {
			// TODO Auto-generated method stub
			return repoDonor.findAll();
		}

		

		public String updateDonorProfile(String usercode, Entityclass_DonorRegistration data) {
			if(repoDonor.existsByUsercodeContains(usercode))
			{
				repoDonor.save(data);
				return "Profile updated successfull";
			}
			else
			{
				return "Donor is not exists";
			}
		}

		public String loginAsDonor(String email, String password) {
			
					List<Entityclass_DonorRegistration> obj=repoDonor.findByEmailAndPassword(email,password);
					if(obj.size()==1)
					{
						Entityclass_DonorRegistration objusercode=obj.get(0);
					
						return objusercode.getUsercode();
					}
					else
						return "Invalid username and Password";
			
		}

		public String updateProfileOfDonor(Entityclass_DonorRegistration data,String loginDonorId) {
			
			
			Entityclass_DonorRegistration user=repoDonor.findByUsercode(loginDonorId);
			
			if(user!=null)
			{
				if(data.getAddress()!=null)
				user.setAddress(data.getAddress());
				if(data.getEmail()!=null)
				user.setEmail(data.getEmail());
				if(data.getOccupation()!=null)
				user.setOccupation(data.getOccupation());
				if(data.getPhone()!=null)
				user.setPhone(data.getPhone());
				if(data.getDonorName()!=null)
				user.setDonorName(data.getDonorName());
				if(data.getPassword()!=null)
					user.setPassword(data.getPassword());
				repoDonor.save(user);
				
				return "Updated Successfully!!!";
			}
			else
			{
				return "Donor"+loginDonorId+" Not Found";
			}
			
			
		}

		public Entityclass_DonorRegistration getdonorDonation(String donorid) {
			// TODO Auto-generated method stub
			return repoDonor.findByUsercode(donorid);
			
		}

		public Map<String,List<Entity_Transparency>> getTransparency() {
			List<Entity_Transparency> record =repotrans.findAllByOrderByDayDesc();
			Map<String,List<Entity_Transparency>> map=new LinkedHashMap<>();
			DateTimeFormatter date=DateTimeFormatter.ofPattern("yyyy-MM");
			for(Entity_Transparency obj:record)
			{
				String month=obj.getDay().format(date);
				map.computeIfAbsent(month, k->new ArrayList<>()).add(obj);
			}
			return map;
			
		}

		
		
		
		
		
		
		
		
}
