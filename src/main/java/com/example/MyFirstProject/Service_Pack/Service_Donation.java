package com.example.MyFirstProject.Service_Pack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.MyFirstProject.entity_pack.Entity_Donation;
import com.example.MyFirstProject.entity_pack.Entity_Smtp;
import com.example.MyFirstProject.entity_pack.Entityclass_DonorRegistration;
import com.example.MyFirstProject.repository_pack.Repository_Charity;
import com.example.MyFirstProject.repository_pack.Repository_Donation;
import com.example.MyFirstProject.repository_pack.Repository_Donor;
import com.example.MyFirstProject.repository_pack.repository_smtp;

import jakarta.mail.internet.MimeMessage;
import lombok.experimental.Helper;
@Service
public class Service_Donation {
	@Autowired
	JavaMailSender jms;

	@Autowired
	Repository_Donation repoclass;
	
	@Autowired
	Repository_Charity charityRepo;
	
	@Autowired
	Repository_Donor donarRepo;
	@Autowired
	repository_smtp smtprepo;
	
	public Entity_Donation addDonateAmount(Entity_Donation data) {
		if(data.getDonor().getDonarId() == null || !donarRepo.existsById(data.getDonor().getDonarId())) {
			throw new RuntimeException("Donar not found");
		}
		return repoclass.save(data);
		
	}
	public List<Entity_Donation> getDonationDetails() {
		return repoclass.findAll();
	}
	public String donateAmount(Entity_Donation data) {
		// TODO Auto-generated method stub
		if(data.getDonor().getDonarId() == null || !donarRepo.existsById(data.getDonor().getDonarId())) {
			throw new RuntimeException("Donar not found");
		}
//		System.out.println(data.getCharity());
		if(data.getCharity().getCharityid()==null||!charityRepo.existsByCharityid(data.getCharity().getCharityid()))
		{
			throw new RuntimeException("charity not found");
		}
		repoclass.save(data);
		Long donor=data.getDonor().getDonarId();
		Entityclass_DonorRegistration obj=donarRepo.findByDonarId(donor);
		System.out.println(obj.getEmail());
		String receiver=obj.getEmail();
		String subject="Donated Successfully";
		String body="Donated Successfully for "+data.getCharity().getCharityid();
		try
		{
			MimeMessage mime=jms.createMimeMessage();
			MimeMessageHelper helper=new MimeMessageHelper(mime);
			helper.setTo(receiver);
			helper.setSubject(subject);
			helper.setText(body);
			Entity_Smtp objofsmtp=new Entity_Smtp();
			objofsmtp.setReceiver(receiver);
			objofsmtp.setSubject(subject);
			objofsmtp.setBody(body);
			jms.send(mime);
			System.out.println("email send ");
			System.out.println(data.getCharity().getCharityid());
			smtprepo.save(objofsmtp);
			
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
		return "Donated Successfully";
		
		
		
	}
//	public List<Entity_Donation> searchDonationByDonor(int charityId) {
////		return repoclass.donoridbycharity(charityId);
//		return  repoclass.findByCharityId(charityId);
//		
//	}

}
