package com.example.MyFirstProject.repository_pack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Transparency;

@Repository
public interface repository_transparency extends JpaRepository<Entity_Transparency,Integer>{

//	List<Entity_Transparency> findByAllOrderByDaydesc = null;
//	List<Entity_Transparency> findAllByOrderByDaydesc = null;

	List<Entity_Transparency> findAllByOrderByDayDesc();

	

}
