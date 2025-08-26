package com.example.MyFirstProject.repository_pack;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Class;
import com.example.MyFirstProject.entity_pack.Entityclass_DonorRegistration;

@Repository
public interface Repository_class extends JpaRepository<Entity_Class, String> {

//	Entityclass_DonorRegistration findByUsercode(String loginDonorId);
	
}
