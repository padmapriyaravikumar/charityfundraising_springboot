package com.example.MyFirstProject.repository_pack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Donation;

@Repository
public interface Repository_Donation extends JpaRepository<Entity_Donation, Long> {

//	List<Entity_Donation> findByCharityId(int charityId);

//	@Query("Select donation,commodity from Entity_Donation where charityId=:charityId")
//	List<String> donoridbycharity(String charityId);
		
}
