package com.example.MyFirstProject.repository_pack;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MyFirstProject.entity_pack.Entity_Smtp;
@Repository
public interface repository_smtp  extends JpaRepository<Entity_Smtp,Integer>{

}
