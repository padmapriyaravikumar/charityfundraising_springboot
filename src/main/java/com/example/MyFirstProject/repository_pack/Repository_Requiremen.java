package com.example.MyFirstProject.repository_pack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Requirement;

import jakarta.transaction.Transactional;

@Repository
public interface Repository_Requiremen extends JpaRepository<Entity_Requirement, Integer>{

	Entity_Requirement findByCharityname(String charityname);

	Entity_Requirement findBycharitycode(String logincharityId);

	boolean existsByCharitycode(String charitycode);

	List<Entity_Requirement> findByCharitycode(String charitycode);
	@Transactional
	void deleteByCharitycode(String charityId);
	@Query("Delete from Entity_Requirement as e where charitycode=:charityId")
	@Modifying
	@Transactional
	void deletedata(String charityId);

//	void deletebyCharitycode(int charityId);

	

}
