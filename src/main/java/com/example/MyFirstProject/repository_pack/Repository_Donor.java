package com.example.MyFirstProject.repository_pack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entityclass_DonorRegistration;

@Repository
public interface Repository_Donor  extends JpaRepository<Entityclass_DonorRegistration, Long>{

	boolean existsByUsercodeContains(String usercode);

	boolean existsByEmail(String email);

//	boolean existsByEmailAndPassword(String email, String password);

	List<Entityclass_DonorRegistration> findByEmail(String email);



	List<Entityclass_DonorRegistration> findByEmailAndPassword(String email, String password);

	boolean existsByUsercode(String loginDonorId);

	Entityclass_DonorRegistration findByUsercode(String loginDonorId);

	Entityclass_DonorRegistration findByDonarId(Long donor);

//	Entityclass_DonorRegistration FindByUsercode(String loginDonorId);

}
