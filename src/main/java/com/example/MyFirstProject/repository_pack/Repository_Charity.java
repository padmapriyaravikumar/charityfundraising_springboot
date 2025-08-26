package com.example.MyFirstProject.repository_pack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Charity;

@Repository
public interface Repository_Charity extends JpaRepository<Entity_Charity, Integer> {

	

	boolean existsByCharityemail(String charityemail);

	List<Entity_Charity> findByCharityemailAndPassword(String charityemail, String password);

//	Entity_Charity findByCharitycode(Entity_Charity data);

	Entity_Charity findByCharitycode(String loginCharityId);

	List<Entity_Charity> findByLocation(String location);

	List<Entity_Charity> findByLocationContains(String location);

	List<Entity_Charity> findByCharitynameContains(String name);

//	Entity_Charity findById(Long charityid);
//
//	boolean existsById(Long charityid);

	Entity_Charity findByCharityid(Long charityid);

	boolean existsByCharityid(Long charityid);

	List<Entity_Charity> findByLocationStartsWith(String location);

	List<Entity_Charity> findByLocationEndsWith(String location);

//	boolean existsById(Long charityid);

}
